<template>
  <div>
    <div class="custom-background">
      <div style="width: 100%;display: flex;justify-content: center;flex-wrap: wrap;">
        <h1 style="width: 100%;text-align: center;">欢迎来到鲈批语录</h1>
        <h2 style="width: 100%;text-align: center;">此处汇集了鲈鱼群中所有英精的逆天发言，供大家观赏</h2>
      </div>
    </div>
    <div class="quotation-list-page">
      <QuotationCard v-for="quotation in quotationList" :key="quotation.id" :quotation="quotation"></QuotationCard>
    </div>
  </div>
</template>

<script>
import QuotationCard from './QuotationCard.vue';
import { getQuotationList } from '../views/quotation'
export default {
  components: {
    QuotationCard
  },
  data() {
    return {
      quotationList: [],
    }
  },
  created() {
    this.getQuotationListInPage();
  },
  methods: {
    toList() {
      this.$router.push({
        name: "quotationlist"
      })
    },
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
.custom-background {
  background-image: url("../components/icons/litfishwhite.jpg");
  background-size: 100% 100%;
  background-attachment: fixed;
  background-position: center;
  background-repeat: no-repeat;
  width: 100vw;
  height: 100vh;
  /* 可选：固定背景不滚动 */
}

.quotation-list-page {
  background-color: transparent;
  max-width: 100%;
  display: flex;
  flex-wrap: nowrap;
  justify-content: center;
  margin: 40px auto;

}
</style>