# テーブル定義書：タスク（t_tasks）
 
## 1. テーブル概要
 
| 項目 | 内容 |
|---|---|
| 論理名 | タスク |
| 物理名 | `t_tasks` |
| スキーマ | `task_app` |
| DBMS | PostgreSQL |
| 概要 | ユーザーが登録するタスク（やること）を管理する。1ユーザーが複数のタスクを持つ。 |
 
## 2. カラム定義
 
| No | 論理名 | 物理名 | データ型 | NOT NULL | デフォルト | キー | 備考 |
|---|---|---|---|---|---|---|---|
| 1 | タスクID | `id` | BIGINT | ○ | 自動採番 | PK | `GENERATED ALWAYS AS IDENTITY`。DBが採番するため、INSERT/UPDATEで値を指定できない |
| 2 | ユーザーID | `user_id` | BIGINT | ○ | なし | FK | `t_users.id` を参照。タスクの持ち主 |
| 3 | タスク名 | `title` | VARCHAR(255) | ○ | なし |  | タスクの名称（255文字まで） |
| 4 | 期日 | `due_date` | DATE | ○ | なし |  | タスクを行う日（カレンダー上の日付） |
| 5 | 時刻 | `due_time` | TIME |  | なし |  | 時刻の指定がなければ NULL |
| 6 | 完了フラグ | `is_done` | BOOLEAN | ○ | `false` |  | `true`：完了、`false`：未完了 |
| 7 | 完了日時 | `completed_at` | TIMESTAMPTZ |  | なし |  | 完了にした日時。未完了の間は NULL |
| 8 | 作成日時 | `created_at` | TIMESTAMPTZ | ○ | `now()` |  | レコードを登録した日時 |
| 9 | 更新日時 | `updated_at` | TIMESTAMPTZ | ○ | `now()` |  | レコードを更新した日時 |
 
## 3. 制約
 
| 種別 | 制約対象 | 内容 |
|---|---|---|
| 主キー | `id` | タスクを一意に識別する |
| 外部キー | `user_id` | `task_app.t_users(id)` を参照。`ON DELETE CASCADE`（ユーザーを削除すると、そのユーザーのタスクも削除される） |
 
## 4. インデックス
 
主キー（`id`）以外のインデックスは、現時点では定義していない。
 
## 5. 補足事項
 
- `id` は `GENERATED ALWAYS` のため、アプリケーションからは値を指定せずに INSERT する。
- `updated_at` は、PostgreSQL が更新時に自動で書き換えない。更新する処理の中で、アプリケーション側で値を設定する。
- `is_done` と `completed_at` の整合性（完了なら完了日時が入っている、など）は、DBの制約ではなく、アプリケーション側で保つ。
- `due_date` と `due_time` は、1つの日時列にせず、分けて持つ。時刻の指定がないタスクを、`due_time` の NULL で表すため。
 
## 6. アプリケーションとの対応
 
| 物理名（DB） | Java（`TTask`） | JSON（APIレスポンス） |
|---|---|---|
| `id` | `id` | `id` |
| `user_id` | `userId` | `userId` |
| `title` | `title` | `title` |
| `due_date` | `dueDate` | `dueDate` |
| `due_time` | `dueTime` | `dueTime` |
| `is_done` | `done` | `done` |
| `completed_at` | `completedAt` | `completedAt` |
| `created_at` | `createdAt` | `createdAt` |
| `updated_at` | `updatedAt` | `updatedAt` |
 
## 7. DDL
 
```sql
CREATE TABLE task_app.t_tasks (
    id           BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    user_id      BIGINT       NOT NULL REFERENCES task_app.t_users(id) ON DELETE CASCADE,
    title        VARCHAR(255) NOT NULL,
    due_date     DATE         NOT NULL,
    due_time     TIME,
    is_done      BOOLEAN      NOT NULL DEFAULT false,
    completed_at TIMESTAMPTZ,
    created_at   TIMESTAMPTZ  NOT NULL DEFAULT now(),
    updated_at   TIMESTAMPTZ  NOT NULL DEFAULT now()
);
```
 