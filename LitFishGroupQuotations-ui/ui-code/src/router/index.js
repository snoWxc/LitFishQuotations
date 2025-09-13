import { createRouter, createWebHistory } from 'vue-router'
import Homeview from '../views/Home.vue'
import QuotationsList from '../views/QuotationsList.vue'
import ChatRoom from '../views/ChatRoom.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'home',
      component: Homeview,
    },
    {
      path: '/quotationlist',
      name: 'quotationlist',
      component: QuotationsList,
    },
    {
      path: '/chatRoom',
      name: 'chatRoom',
      component: ChatRoom,
    },
  ],
})

export default router
