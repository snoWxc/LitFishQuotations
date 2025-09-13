import { defineConfig, loadEnv } from 'vite'
import vue from '@vitejs/plugin-vue' // 根据你的框架选择
import path from 'path'
import autoprefixer from 'autoprefixer' // 直接导入

export default defineConfig(({ mode }) => {
  // 加载环境变量
  const env = loadEnv(mode, process.cwd(), '')

  return {
    // 项目根目录（默认是 process.cwd()）
    root: path.resolve(__dirname, './'),

    // 基础公共路径
    base: env.VITE_BASE_URL || '/',

    // 插件配置
    plugins: [vue()], // 根据实际使用的框架调整

    // 开发服务器配置
    server: {
      port: 5173, // 默认端口
      open: true, // 自动打开浏览器
      strictPort: true, // 端口占用时直接退出
      proxy: {
        // API 代理配置（解决跨域问题）
        '/api': {
          target: 'http://localhost:8089/', // 你的SpringBoot后端地址
          changeOrigin: true,
          rewrite: (path) => path.replace(/^\/api/, ''), // 可选，重写路径
        },
      },
    },

    // 构建配置
    build: {
      outDir: 'dist', // 打包输出目录
      assetsDir: 'assets', // 静态资源目录
      sourcemap: mode !== 'production', // 非生产环境生成sourcemap
      minify: 'terser', // 代码压缩工具
      terserOptions: {
        compress: {
          drop_console: mode === 'production', // 生产环境移除console
        },
      },
      rollupOptions: {
        output: {
          // 代码分割配置
          manualChunks(id) {
            if (id.includes('node_modules')) {
              return id.toString().split('node_modules/')[1].split('/')[0].toString()
            }
          },
        },
      },
    },

    // 解析配置
    resolve: {
      alias: {
        '@': path.resolve(__dirname, './src'), // 路径别名
        '~bootstrap': path.resolve(__dirname, 'node_modules/bootstrap'), // 示例：bootstrap别名
      },
      extensions: ['.js', '.vue', '.json'], // 导入时省略的扩展名
    },

    // CSS 配置
    css: {
      preprocessorOptions: {
        scss: {
          additionalData: `@import "@/assets/styles/variables.scss";`, // 全局scss变量
        },
      },
      // postcss: {
      //   plugins: [
      //     require('autoprefixer'), // 自动添加浏览器前缀
      //   ],
      // },
    },

    // 环境变量配置（通过 import.meta.env 访问）
    define: {
      'process.env': {},
      __APP_VERSION__: JSON.stringify(process.env.npm_package_version),
    },

    // 优化配置
    optimizeDeps: {
      include: ['vue', 'axios', 'lodash-es'], // 预构建的依赖项
    },
  }
})
