<template>
  <div class="chat-container">
    <h2>鲈批聊天室</h2>
    <div v-if="error" class="error-message">{{ error }}</div>
    <div v-else>
      <div class="connection-status">
        <span :class="['status-indicator', connected ? 'connected' : 'disconnected']"></span>
        {{ connected ? '已连接' : '已断开' }}
      </div>

      <div ref="messagesContainer" class="messages-container">
        <div v-for="(msg, index) in messages" :key="index" :class="['message', msg.type]">
          <span class="timestamp">{{ formatTime(msg.timestamp) }}</span>
          <span class="username">{{ msg.username }}:</span>
          <span class="content">{{ msg.content }}</span>
        </div>
      </div>

      <div class="input-area">
        <input v-model="inputMessage" @keyup.enter="sendMessage" placeholder="输入消息..." :disabled="!connected">
        <button @click="sendMessage" :disabled="!connected || !inputMessage.trim()">发送</button>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'ChatRoom',
  data() {
    return {
      socket: null,
      messages: [],
      connected: false,
      error: null,
      userName: '',
      inputMessage: ''
    }
  },
  computed: {
    wsUrl() {
      return 'ws://localhost:8089/chat'
    }
  },
  mounted() {
    this.connect()
  },
  beforeUnmount() {
    this.disconnect()
  },
  methods: {
    connect() {
      this.socket = new WebSocket(this.wsUrl)

      this.socket.onopen = () => {
        this.connected = true
        const name = prompt('请输入您的用户名:') || '匿名用户'
        this.userName = name
        this.sendWsMessage({ type: 'system', content: `${name} 加入了聊天室` })
      }

      this.socket.onmessage = (event) => {
        try {
          const data = JSON.parse(event.data)
          this.messages.push({
            userName: data.userName,
            content: data.content,
            timestamp: data.timestamp || Date.now(),
            type: data.type || 'message'
          })
          this.$nextTick(this.scrollToBottom)
        } catch (e) {
          // 如果不是JSON，当作纯文本处理
          let curMsg;
          curMsg = {
            type: 'message',
            content: event.data,
            timestamp: Date.now()
          };
          this.messages.push(curMsg)
        }
      }

      this.socket.onclose = () => {
        this.connected = false
        this.messages.push({
          userName: '系统',
          content: '连接已断开',
          timestamp: Date.now(),
          type: 'system'
        })
      }

      this.socket.onerror = (err) => {
        this.error = 'WebSocket 连接错误'
        console.error('WebSocket 错误:', err)
      }
    },
    sendWsMessage(message) {
      if (this.socket?.readyState === WebSocket.OPEN) {
        console.log(this.userName)
        this.socket.send(JSON.stringify({
          userName: this.userName,
          type: message.type || 'message',
          content: message.content,
          timestamp: Date.now()
        }))
      }
    },
    sendMessage() {
      if (this.inputMessage.trim()) {
        this.sendWsMessage({ content: this.inputMessage.trim() })
        this.inputMessage = ''
        this.scrollToBottom()
      }
    },
    scrollToBottom() {
      const container = this.$refs.messagesContainer
      if (container) {
        container.scrollTop = container.scrollHeight
      }
    },
    disconnect() {
      if (this.socket) {
        this.socket.close()
      }
    },
    formatTime(timestamp) {
      return new Date(timestamp).toLocaleTimeString()
    }
  }
}
</script>

<style scoped>
.chat-container {
  max-width: 800px;
  margin: 0 auto;
  padding: 20px;
  background-color: #f5f5f5;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
}

.error-message {
  color: #ff4444;
  padding: 10px;
  background-color: #ffeeee;
  border-radius: 4px;
  margin-bottom: 15px;
}

.connection-status {
  display: flex;
  align-items: center;
  margin-bottom: 10px;
  font-size: 14px;
  color: #666;
}

.status-indicator {
  width: 10px;
  height: 10px;
  border-radius: 50%;
  margin-right: 8px;
}

.status-indicator.connected {
  background-color: #4CAF50;
}

.status-indicator.disconnected {
  background-color: #F44336;
}

.messages-container {
  height: 500px;
  overflow-y: auto;
  padding: 15px;
  background-color: white;
  border-radius: 4px;
  margin-bottom: 15px;
  border: 1px solid #ddd;
}

.message {
  margin-bottom: 12px;
  padding: 8px 12px;
  border-radius: 4px;
  line-height: 1.5;
}

.message.system {
  background-color: #f0f7ff;
  color: #0066cc;
}

.message .timestamp {
  font-size: 12px;
  color: #999;
  margin-right: 8px;
}

.message .username {
  font-weight: bold;
  margin-right: 5px;
}

.input-area {
  display: flex;
  gap: 10px;
}

.input-area input {
  flex: 1;
  padding: 10px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 16px;
}

.input-area input:disabled {
  background-color: #f5f5f5;
}

.input-area button {
  padding: 10px 20px;
  background-color: #4CAF50;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 16px;
}

.input-area button:disabled {
  background-color: #cccccc;
  cursor: not-allowed;
}

.input-area button:hover:not(:disabled) {
  background-color: #45a049;
}
</style>