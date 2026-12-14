import { defineConfig, loadEnv } from 'vite';
import react from '@vitejs/plugin-react';

export default defineConfig(({ mode }) => {
	const env = loadEnv(mode, '..', ['API_PORT', 'FRONTEND_PORT']);
	return {
		envDir: '..',
		plugins: [react()],
		server: {
			port: Number(env.FRONTEND_PORT || 5173),
			strictPort: true,
			proxy: { '/api': `http://127.0.0.1:${env.API_PORT || 8080}` }
		}
	};
});
