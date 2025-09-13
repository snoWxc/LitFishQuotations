<script setup>
import { comment } from 'postcss';
import { RouterLink, RouterView } from 'vue-router'
</script>

<template>
  <router-view v-slot="{ Component }">
    <!-- <keep-alive> -->
    <component :is="Component"></component>
    <!-- </keep-alive> -->
  </router-view>
</template>

<style scoped></style>
