import { useState } from 'react'
import type { FormEvent } from 'react'
import { useNavigate } from 'react-router-dom'
import './LoginPage.css'

export default function LoginPage() {
  const navigate = useNavigate()
  const [username, setUsername] = useState('')
  const [password, setPassword] = useState('')
  const [error, setError] = useState<string | null>(null)

  const handleSubmit = async (e: FormEvent) => {
    e.preventDefault()
    setError(null)

    try {
      const res = await fetch('/login/authenticate', {
        method: 'POST',
        headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
        body: new URLSearchParams({ username, password }),
      })

    if (res.ok) {
      window.location.href = '/'  // ページをリロードしてセッションCookieを反映させる
      return
    }

    if (res.status === 401) {
      setError('ユーザー名またはパスワードが正しくありません。')
      return
    }

    setError(`ログインに失敗しました（${res.status}）`)
  } catch {
    setError('サーバーに接続できませんでした。')
  }
  }

  return (
    <div className="login-page">
      <main className="login-panel">
        <div className="brand">
          <span className="brand-mark" aria-hidden="true" />
          <span className="brand-name">Task Manager</span>
        </div>

        <h1 className="login-title">ログイン</h1>
        <p className="login-lead">ユーザー名とパスワードを入力してください。</p>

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
            <label htmlFor="password">パスワード</label>
            <input
              type="password"
              id="password"
              name="password"
              autoComplete="current-password"
              required
              value={password}
              onChange={(e) => setPassword(e.target.value)}
            />
          </div>

          <button type="submit" className="login-button">ログイン</button>
        </form>

        <p className="login-foot">
          アカウントをお持ちでない場合は <a href="/register">新規登録</a>
        </p>
      </main>
    </div>
  )
}
