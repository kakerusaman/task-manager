import { useMemo, useState, useEffect } from 'react'
import Calendar from './components/Calendar'
import SideNav from './components/SideNav'
import TaskAddPanel from './components/TaskAddPanel'
import TaskDialog from './components/TaskDialog'
import TaskList from './components/TaskList'
import type { Mode, ReportText, TaskWithReport } from './types'
import { formatLongDate, parseDateKey, toDateKey } from './utils/date'
import SettingsPanel from './components/SettingsPanel'
import { useSettings } from './hooks/useSettings'
import './App.css'

/** タスク一覧を取得する（GET /task） */
const fetchTasks = async (): Promise<TaskWithReport[]> => {
  const res = await fetch('/task')
  // 未認証で /login にリダイレクトされた場合、HTMLが返るので判定
  const contentType = res.headers.get('content-type') ?? ''
  if (!contentType.includes('application/json')) {
    throw new Error('UNAUTHORIZED')
  }
  if (!res.ok) throw new Error(`HTTP ${res.status}`)
  return res.json()
}

export default function App() {
  const todayKey = toDateKey(new Date())
  const [tasks, setTasks] = useState<TaskWithReport[]>([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState<string | null>(null)
  const [selectedKey, setSelectedKey] = useState(todayKey)
  const [mode, setMode] = useState<Mode>('manage')
  const [openId, setOpenId] = useState<number | null>(null)
  const { settings, updateSettings } = useSettings()

  useEffect(() => {
    let cancelled = false
    const load = async () => {
      try {
        const data = await fetchTasks()
        if (!cancelled) {
          setTasks(data)
        }
      } catch (e) {
        if (!cancelled) {
          if (e instanceof Error && e.message === 'UNAUTHORIZED') {
            window.location.href = '/login'
            return
          }
          setError('タスクの取得に失敗しました')
          console.error('エラー:', e)
        }
      } finally {
        if (!cancelled) {
          setLoading(false)
        }
      }
    }
    load()
    return () => { cancelled = true }
  }, [])

  // 日付ごとのタスク件数（カレンダーの印に使う）
  const taskCounts = useMemo(() => {
    const counts: Record<string, number> = {}
    tasks.forEach(({ task }) => {
      counts[task.dueDate] = (counts[task.dueDate] ?? 0) + 1
    })
    return counts
  }, [tasks])

  // 選択中の日のタスク（時間ありを時刻順に、時間なしを後ろに）
  const selectedTasks = useMemo(
    () =>
      tasks
        .filter((item) => item.task.dueDate === selectedKey)
        .sort((a, b) => (a.task.dueTime ?? '99:99').localeCompare(b.task.dueTime ?? '99:99')),
    [tasks, selectedKey],
  )

  // ↓ フック（useState / useEffect / useMemo）はここまでで終わり
  //   早期returnは、すべてのフックの「後」に置く
  if (loading) return <p>読み込み中...</p>
  if (error) return <p>{error}</p>

  const openItem = tasks.find((item) => item.task.id === openId) ?? null

  // タスクを選択中の日に追加する（POST /add）
  const addTask = async (title: string, time: string | undefined) => {
    try {
      const res = await fetch('/add', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({
          title,
          dueDate: selectedKey, // "YYYY-MM-DD" 形式
          dueTime: time ?? null,
        }),
      })
      if (!res.ok) throw new Error(`HTTP ${res.status}`)

      // 返却される形に依存しないよう、追加後に一覧を取り直す
      setTasks(await fetchTasks())
    } catch (e) {
      console.error('追加エラー:', e)
      alert('タスクの追加に失敗しました')
    }
  }

  // ※ 削除・未完了に戻すは、まだ画面上の更新だけ（APIにはつないでいない）
  const deleteTask = (id: number) => setTasks((prev) => prev.filter((item) => item.task.id !== id))

  // 「閉じる」：学習報告・学習時間を保存して、タスクを完了にする（PUT /task/{id}/complete）
  // URL の {id} が t_task_reports.task_id になり、t_tasks.id と紐づく
  const completeTask = async (id: number, text: ReportText, hours: number | undefined) => {
    try {
      const res = await fetch(`/task/${id}/complete`, {
        method: 'PUT',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({
          summary: text.summary,
          explanation: text.explanation,
          example: text.example,
          hours: hours ?? null,
        }),
      })
      if (!res.ok) throw new Error(`HTTP ${res.status}`)

      // DBに保存された内容を、取り直して表示する
      setTasks(await fetchTasks())
      setOpenId(null) // 成功したときだけ閉じる（失敗時は入力内容を残す）
    } catch (e) {
      console.error('完了エラー:', e)
      alert('タスクの完了に失敗しました')
    }
  }

  const reopenTask = (id: number) => {
    setTasks((prev) =>
      prev.map((item) =>
        item.task.id === id ? { ...item, task: { ...item.task, done: false, completedAt: null } } : item,
      ),
    )
    setOpenId(null)
  }

  const selectedDate = parseDateKey(selectedKey)
  const listTitle =
    selectedKey === todayKey
      ? '今日のタスク'
      : `${selectedDate.getMonth() + 1}月${selectedDate.getDate()}日のタスク`

  return (
    <div className="app">
      <header className="app-header">
        <div className="brand">
          <span className="brand-mark" aria-hidden="true" />
          <span className="brand-name">Task Manager</span>
        </div>
        <p className="today-label">{formatLongDate(new Date())}</p>
      </header>

      <div className="shell">
        <SideNav mode={mode} onChange={setMode} />

        <main className="layout">
          {mode === 'settings' ? (
            <SettingsPanel settings={settings} onChange={updateSettings} />
          ) : (
            <>
              <Calendar
                selectedKey={selectedKey}
                todayKey={todayKey}
                taskCounts={taskCounts}
                onSelect={setSelectedKey}
              />
              {mode === 'add' ? (
                <TaskAddPanel
                  dateKey={selectedKey}
                  todayKey={todayKey}
                  tasks={selectedTasks}
                  onAdd={addTask}
                  onDelete={deleteTask}
                />
              ) : (
                <TaskList title={listTitle} tasks={selectedTasks} onOpen={setOpenId} />
              )}
            </>
          )}
        </main>
      </div>

      <TaskDialog
        item={openItem}
        onDismiss={() => setOpenId(null)}
        onComplete={completeTask}
        onReopen={reopenTask}
      />
    </div>
  )
}