<template>
  <div class="quotationMainCard">
    <div class="quotation">
      <h2 style="width: 100%;">{{ quotation.byWho }}</h2>
      <span class="attribute">{{ quotation.content }}</span>
      <span>{{ quotation.date }}</span>
      <span>{{ quotation.howIncredible }}</span>
    </div>
  </div>
</template>

<script>
export default {
  props: {
    quotation: {
      type: Object,
      required: true,
      default: () => ({
        id: null,
        content: '',
        byWho: '',
        howIncredible: 0,
        date: ''
      })
    }
  },
  computed: {
    // 格式化日期显示
    formattedDate() {
      if (!this.quotation.date) return '未知日期';
      const date = new Date(this.quotation.date);
      return date.toLocaleDateString('zh-CN', {
        year: 'numeric',
        month: 'long',
        day: 'numeric',
      });
    },
    // 截取摘要，防止过长
    truncatedContent() {
      const maxLength = 120; // 摘要最大长度
      if (this.quotation.content.length > maxLength) {
        return this.quotation.content.substring(0, maxLength) + '...';
      }
      return this.quotation.content;
    },
  },
  data() {
    return {

    }
  },

}
</script>

<style>
.quotationMainCard {
  width: 30%;
  background-color: rgba(255, 255, 255, 0.2);
  /* 透明背景 */
  backdrop-filter: blur(50px);
  /* 模糊强度 */
  -webkit-backdrop-filter: blur(10px);
  /* Safari 兼容 */
  border: 1px solid rgba(255, 255, 255, 0.1);
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.quotation {
  display: flex;
  flex-wrap: wrap;
}

.attribute {
  width: 100%;
}
</style>