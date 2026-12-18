import '../settings.css'
import { DEFAULT_SETTINGS, MAX_QUIZ_PER_DAY } from '../settings'
import type { Settings } from '../settings'

type Props = {
  settings: Settings
  onChange: (patch: Partial<Settings>) => void
}

const COUNTS = Array.from({ length: MAX_QUIZ_PER_DAY }, (_, i) => i + 1)

export default function SettingsPanel({ settings, onChange }: Props) {
  return (
    <section className="panel settings" aria-labelledby="settings-title">
      <h2 id="settings-title">設定</h2>
      <p className="settings-note">変更は、自動で保存されます。</p>

      {/* ---------- 問題出題設定 ---------- */}
      <section className="settings-section" aria-labelledby="quiz-title">
        <h3 id="quiz-title">問題出題設定</h3>

        <div className="switch-row">
          <div>
            <p className="switch-label" id="quiz-switch-label">
              問題を出題する
            </p>
            <p className="settings-desc">OFFにすると、問題は出題されません。</p>
          </div>
          <label className="switch">
            <input
              type="checkbox"
              role="switch"
              checked={settings.quizEnabled}
              aria-labelledby="quiz-switch-label"
              onChange={(e) => onChange({ quizEnabled: e.target.checked })}
            />
            <span className="switch-track" aria-hidden="true" />
          </label>
        </div>

        <fieldset className="settings-fieldset quiz-count" disabled={!settings.quizEnabled}>
          <legend>
            1日の出題数
            <span className="settings-limit">（最大{MAX_QUIZ_PER_DAY}問）</span>
          </legend>
          <div className="seg-radio">
            {COUNTS.map((n) => (
              <label key={n}>
                <input
                  type="radio"
                  name="quizPerDay"
                  value={n}
                  checked={settings.quizPerDay === n}
                  onChange={() => onChange({ quizPerDay: n })}
                />
                <span>{n}問</span>
              </label>
            ))}
          </div>
        </fieldset>
      </section>

      <div className="settings-actions">
        <button type="button" className="btn-ghost" onClick={() => onChange(DEFAULT_SETTINGS)}>
          初期設定に戻す
        </button>
      </div>
    </section>
  )
}
