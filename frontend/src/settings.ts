export type Settings = {
  /** 問題の出題：ON / OFF */
  quizEnabled: boolean
  /** 1日の出題数（1〜MAX_QUIZ_PER_DAY） */
  quizPerDay: number
}

/** 1日の出題数の上限 */
export const MAX_QUIZ_PER_DAY = 5

export const DEFAULT_SETTINGS: Settings = {
  quizEnabled: true,
  quizPerDay: 3,
}
