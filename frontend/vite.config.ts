import react from '@vitejs/plugin-react'
import { defineConfig } from 'vite'

// https://vite.dev/config/
export default defineConfig({
  plugins: [react()],
  server: {
    proxy: {
      '/task': 'http://localhost:8080',
      '/login/authenticate': 'http://localhost:8080',
      '/add': 'http://localhost:8080',
    },
  },
})
