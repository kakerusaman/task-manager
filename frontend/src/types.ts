/** 学習報告（マスク用の {{ }} を含んだ文字列のまま保存する） */
export type Report = {
  taskId: number;
  summary: string;
  explanation: string;
  example: string;
  hours: number | null;
  createdAt: string;
  updatedAt: string;
};

export type Task = {
  id: number;
  userId: number;
  title: string;
  dueDate: string;
  dueTime: string | null;
  done: boolean; // APIのJSONのキーは "done"（isDone ではない）
  completedAt: string | null;
  createdAt: string;
  updatedAt: string;
};

/** ダイアログで編集する、報告の文章部分（概要・解説・具体例） */
export type ReportText = Pick<Report, 'summary' | 'explanation' | 'example'>;

/** GET /task が返す1件分（Java の TTaskWithReport に対応）。報告がなければ taskReports は null */
export type TaskWithReport = {
  task: Task;
  taskReports: Report | null;
};

/** 画面の表示モード（左の切り替えで選ぶ） */
export type Mode = 'add' | 'manage' | 'settings'
