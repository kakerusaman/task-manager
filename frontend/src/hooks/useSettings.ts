import { useEffect, useState } from 'react'
import { DEFAULT_SETTINGS, MAX_QUIZ_PER_DAY } from '../settings'
import type { Settings } from '../settings'

const STORAGE_KEY = 'task-manager:settings'

/** 保存された値や入力値を、安全な範囲に整える（知らない項目は無視する） */
const sanitize = (v: Partial<Settings>): Settings => {
  const quizEnabled = typeof v.quizEnabled === 'boolean' ? v.quizEnabled : DEFAULT_SETTINGS.quizEnabled
  const n = Math.round(Number(v.quizPerDay))
  const quizPerDay = Number.isFinite(n)
    ? Math.min(MAX_QUIZ_PER_DAY, Math.max(1, n))
    : DEFAULT_SETTINGS.quizPerDay
  return { quizEnabled, quizPerDay }
}

const load = (): Settings => {
  try {
    const raw = localStorage.getItem(STORAGE_KEY)
    return raw ? sanitize(JSON.parse(raw)) : DEFAULT_SETTINGS
  } catch {
    return DEFAULT_SETTINGS // 読めないとき・壊れているときは、初期設定にする
  }
}

export function useSettings() {
  const [settings, setSettings] = useState<Settings>(load)

  // 変更のたびに、ブラウザへ保存する
  useEffect(() => {
    try {
      localStorage.setItem(STORAGE_KEY, JSON.stringify(settings))
    } catch {
      // 保存できなくても、画面の動作は続ける
    }
  }, [settings])

  const updateSettings = (patch: Partial<Settings>) =>
    setSettings((prev) => sanitize({ ...prev, ...patch }))

  return { settings, updateSettings }
}
