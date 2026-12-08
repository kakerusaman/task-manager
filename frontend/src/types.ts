/** 学習報告（マスク用の {{ }} を含んだ文字列のまま保存する） */
export type TaskReport = {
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
  isDone: boolean;
  completedAt: string | null;
  createdAt: string;
  updatedAt: string;
};

/** 画面の表示モード（左の切り替えで選ぶ） */
export type Mode = 'add' | 'manage'
