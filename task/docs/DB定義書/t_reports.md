# テーブル定義書：学習報告（t_task_reports）
 
## 1. テーブル概要
 
| 項目 | 内容 |
|---|---|
| 論理名 | 学習報告 |
| 物理名 | `t_task_reports` |
| スキーマ | `task_app` |
| DBMS | PostgreSQL |
| 概要 | タスクを完了するときに記録する、学習の報告（概要・解説・具体例・学習時間）を管理する。タスクと1対1の関係で、報告がまだないタスクには、レコードが存在しない。 |
 
## 2. カラム定義
 
| No | 論理名 | 物理名 | データ型 | NOT NULL | デフォルト | キー | 備考 |
|---|---|---|---|---|---|---|---|
| 1 | タスクID | `task_id` | BIGINT | ○ | なし | PK, FK | `t_tasks.id` を参照。主キーを兼ねるため、1つのタスクにつき報告は1件まで |
| 2 | 概要 | `summary` | TEXT | ○ | `''`（空文字） |  | 学習内容の概要。長さの制限なし |
| 3 | 解説 | `explanation` | TEXT | ○ | `''`（空文字） |  | 学習内容の解説。長さの制限なし |
| 4 | 具体例 | `example` | TEXT | ○ | `''`（空文字） |  | 学習内容の具体例。長さの制限なし |
| 5 | 学習時間 | `hours` | NUMERIC(4,2) |  | なし |  | 単位は時間（例：1.5）。未入力は NULL。0以上24以下 |
| 6 | 作成日時 | `created_at` | TIMESTAMPTZ | ○ | `now()` |  | レコードを登録した日時 |
| 7 | 更新日時 | `updated_at` | TIMESTAMPTZ | ○ | `now()` |  | レコードを更新した日時 |
 
## 3. 制約
 
| 種別 | 制約対象 | 内容 |
|---|---|---|
| 主キー | `task_id` | 報告を一意に識別する。タスクと1対1にするため、外部キーと兼ねる |
| 外部キー | `task_id` | `task_app.t_tasks(id)` を参照。`ON DELETE CASCADE`（タスクを削除すると、その報告も削除される） |
| CHECK | `hours` | `hours >= 0 AND hours <= 24`（NULL は許可） |
 
## 4. インデックス
 
主キー（`task_id`）以外のインデックスは、現時点では定義していない。
 
## 5. 補足事項
 
- `summary`・`explanation`・`example` には、復習用の伏せ字の記号 `{{ }}` を含んだ文字列を、そのまま保存する（例：`VPCは{{仮想ネットワーク}}`）。記号の解釈は、画面（React）側だけで行う。
- 3つの文章の列は、未入力のとき、NULL ではなく空文字（`''`）で保存する。
- `hours` は、`NUMERIC(4,2)`（整数部2桁、小数部2桁）。誤差が出ないよう、`FLOAT` 系ではなく `NUMERIC` を使う。範囲は CHECK 制約で 0〜24 に制限している。
- `updated_at` は、PostgreSQL が更新時に自動で書き換えない。更新する処理の中で、アプリケーション側で値を設定する。
- 登録と更新は、`task_id` の重複を避けるため、`INSERT ... ON CONFLICT (task_id) DO UPDATE` で、1つのSQLにまとめられる。
- タスクを「未完了に戻す」場合も、報告は削除せず、そのまま残す。
- 一覧取得では `t_tasks` と `LEFT JOIN` するため、報告のないタスクは、報告側の列がすべて NULL になる。
 
## 6. アプリケーションとの対応
 
| 物理名（DB） | Java（`TTaskReports`） | JSON（`taskReports` の中） |
|---|---|---|
| `task_id` | `taskId` | `taskId` |
| `summary` | `summary` | `summary` |
| `explanation` | `explanation` | `explanation` |
| `example` | `example` | `example` |
| `hours` | `hours` | `hours` |
| `created_at` | `createdAt` | `createdAt` |
| `updated_at` | `updatedAt` | `updatedAt` |
 
## 7. DDL
 
```sql
-- 学習報告（タスクと1対1）
CREATE TABLE task_app.t_task_reports (
    task_id     BIGINT       PRIMARY KEY REFERENCES task_app.t_tasks(id) ON DELETE CASCADE,
    summary     TEXT         NOT NULL DEFAULT '',   -- 概要
    explanation TEXT         NOT NULL DEFAULT '',   -- 解説
    example     TEXT         NOT NULL DEFAULT '',   -- 具体例
    hours       NUMERIC(4,2) CHECK (hours >= 0 AND hours <= 24),  -- 学習時間（未入力はNULL）
    created_at  TIMESTAMPTZ  NOT NULL DEFAULT now(),
    updated_at  TIMESTAMPTZ  NOT NULL DEFAULT now()
);
```
 