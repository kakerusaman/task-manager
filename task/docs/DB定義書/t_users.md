# テーブル定義書：ユーザー（t_users）
 
## 1. テーブル概要
 
| 項目 | 内容 |
|---|---|
| 論理名 | ユーザー |
| 物理名 | `t_users` |
| スキーマ | `task_app` |
| DBMS | PostgreSQL |
| 概要 | アプリケーションにログインするユーザーのアカウント情報を管理する。タスク（`t_tasks`）の持ち主となる。 |
 
## 2. カラム定義
 
| No | 論理名 | 物理名 | データ型 | NOT NULL | デフォルト | キー | 備考 |
|---|---|---|---|---|---|---|---|
| 1 | ユーザーID | `id` | BIGINT | ○ | 自動採番 | PK | `GENERATED ALWAYS AS IDENTITY`。DBが採番するため、INSERT/UPDATEで値を指定できない |
| 2 | ユーザー名 | `username` | VARCHAR(50) | ○ | なし | UNIQUE | ログインに使う名前（50文字まで）。重複して登録できない |
| 3 | パスワード | `password` | VARCHAR(255) | ○ | なし |  | パスワードをハッシュ化した値。元のパスワードは保存しない |
| 4 | 作成日時 | `created_at` | TIMESTAMPTZ | ○ | `now()` |  | アカウントを登録した日時 |
| 5 | ロール | `role` | VARCHAR(10) | ○ | なし |  | ユーザーの権限。`ROLE_USER` など、Spring Securityのロール形式で保存する |
 
## 3. 制約
 
| 種別 | 制約対象 | 内容 |
|---|---|---|
| 主キー | `id` | ユーザーを一意に識別する |
| 一意制約 | `username` | 同じユーザー名を、複数のユーザーに登録できない |
 
## 4. インデックス
 
| インデックス | 対象列 | 内容 |
|---|---|---|
| 主キーのインデックス | `id` | 主キーの作成時に、自動で作られる |
| 一意制約のインデックス | `username` | 一意制約の作成時に、自動で作られる。ログイン時のユーザー名での検索にも使われる |
 
## 5. 補足事項
 
- `password` には、**ハッシュ化した値だけ**を保存する。元のパスワードは、どこにも保存しない。ハッシュ化には、BCrypt や Argon2 などの、パスワード用のハッシュ関数を使う。
- `password` の値は、APIのレスポンス（JSON）やログに含めない。
- `username` の一意制約は、大文字と小文字を区別する。`Taro` と `taro` は、別のユーザー名として登録できる。区別したくない場合は、アプリ側で小文字に統一するなどの対応が必要。
- 更新日時の列はない。パスワードの変更日時などを記録したい場合は、列を追加する。
- `id` は `GENERATED ALWAYS` のため、アプリケーションからは値を指定せずに INSERT する。
 
## 6. 関連テーブル
 
| テーブル | 関係 | 内容 |
|---|---|---|
| `t_tasks` | 1対多 | `t_tasks.user_id` が、このテーブルの `id` を参照する |
 
`t_tasks` の外部キーは `ON DELETE CASCADE` のため、**ユーザーを削除すると、そのユーザーのタスクが削除される**。さらに、タスクに紐づく学習報告（`t_task_reports`）も、あわせて削除される。
 
```
t_users (1) ──< t_tasks (多) ──(1対1)── t_task_reports
```
 
## 7. DDL
 
```sql
CREATE TABLE task_app.t_users (
    id            BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    username      VARCHAR(50)  NOT NULL UNIQUE,
    password      VARCHAR(255) NOT NULL,
    created_at    TIMESTAMPTZ  NOT NULL DEFAULT now(),
    role          VARCHAR(10)  NOT NULL
);
```
 