import { useState } from 'react'
import type { FormEvent } from 'react'
import './LoginPage.css'

export default function RegisterPage() {
  const [username, setUsername] = useState('')
  const [email, setEmail] = useState('')
  const [password, setPassword] = useState('')
  const [error, setError] = useState<string | null>(null)

  const handleSubmit = async (e: FormEvent) => {
    e.preventDefault()
    setError(null)

    try {
      const res = await fetch('/register', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ username, email, password }),
      })

      if (res.redirected) {
        window.location.href = res.url
        return
      }

      if (res.ok) {
        window.location.href = '/login'
        return
      }

      setError('登録に失敗しました。入力内容を確認してください。')
    } catch {
      setError('登録に失敗しました。もう一度お試しください。')
    }
  }

  return (
    <div className="login-page">
      <main className="login-panel">
        <div className="brand">
          <span className="brand-mark" aria-hidden="true" />
          <span className="brand-name">Task Manager</span>
        </div>

        <h1 className="login-title">新規登録</h1>
        <p className="login-lead">ユーザー名、メールアドレス、パスワードを入力してください。</p>

        {error && (
          <p className="login-notice login-notice--error" role="alert">
            {error}
          </p>
        )}

        <form onSubmit={handleSubmit}>
          <div className="login-field">
            <label htmlFor="username">ユーザー名</label>
            <input
              type="text"
              id="username"
              name="username"
              autoComplete="username"
              autoFocus
              required
              value={username}
              onChange={(e) => setUsername(e.target.value)}
            />
          </div>

          <div className="login-field">
            <label htmlFor="email">メールアドレス</label>
            <input
              type="email"
              id="email"
              name="email"
              autoComplete="email"
              required
              value={email}
              onChange={(e) => setEmail(e.target.value)}
            />
          </div>

          <div className="login-field">
            <label htmlFor="password">パスワード</label>
            <input
              type="password"
              id="password"
              name="password"
              autoComplete="new-password"
              required
              value={password}
              onChange={(e) => setPassword(e.target.value)}
            />
          </div>

          <button type="submit" className="login-button">登録</button>
        </form>

        <p className="login-foot">
          既にアカウントをお持ちの場合は <a href="/login">ログイン</a>
        </p>
      </main>
    </div>
  )
}
