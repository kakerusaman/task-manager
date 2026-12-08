/** "09:30:00" → "09:30"（秒を切り落とす）。null のときは undefined */
export const toHHmm = (time: string | null): string | undefined => (time ? time.slice(0, 5) : undefined)
