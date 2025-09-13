<template>
  <div class="back_ground">

  </div>
</template>

<script>
import { getQuotationList } from '../views/quotation'
import QuotationCard from './QuotationCard.vue';
export default {
  components: {
    QuotationCard
  },
  data() {
    return {
      queryForm: {},
      quotationList: [],
    }
  },
  created() {
    console.log("进来了")
    this.getQuotationListInPage();
  },
  methods: {
    getQuotationListInPage() {
      getQuotationList(this.queryForm).then(res => {
        if (res.code == 200) {
          this.quotationList = res.rows
        }
      })
    }
  }
}
</script>

<style scope>
/* .back_ground {
  background-image: url("../components/icons/litfishwhite.jpg");
  background-size: 100% 100%;
  background-attachment: fixed;
  background-position: center;
  background-repeat: no-repeat;
  width: 100vw;
  height: 100vh;
  opacity: 0.7
} */
.back_ground {
  position: relative;
  /* 必须是相对定位，以便伪元素绝对定位 */
  width: 100vw;
  height: 100vh;
  /* 移除这里的 background-image 和 opacity */
  /* background-image: url("../components/icons/litfishwhite.jpg"); */
  /* opacity: 0.7; */
  /* 其他你需要的样式 */
  overflow: hidden;
  /* 防止伪元素超出边界 */
}

.back_ground::before {
  content: '';
  /* 伪元素必须有 content 属性 */
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background-image: url("../components/icons/litfishwhite.jpg");
  background-size: cover;
  /* 使用 cover 更常见，保证图片铺满 */
  background-attachment: fixed;
  background-position: center;
  background-repeat: no-repeat;
  opacity: 0.2;
  /* 只对伪元素（背景图片）应用透明度 */
  z-index: -1;
  /* 将伪元素放在内容下方 */
}

/* 示例：确保内容在伪元素上方 */
.back_ground .content {
  position: relative;
  /* 确保内容在 z-index: -1 的伪元素之上 */
  z-index: 1;
  color: black;
  /* 你的文本颜色，不会受背景透明度影响 */
  font-size: 2em;
  text-align: center;
  padding-top: 200px;
}


.quotation-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  /* 响应式布局 */
  gap: 25px;
  /* 卡片之间的间距 */
}
</style>