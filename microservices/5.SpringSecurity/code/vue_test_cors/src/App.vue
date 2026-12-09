<script setup lang="ts">

  import axios from 'axios';

  // 使用axios发送一个ajax请求
  // 页面打开的时候就发送请求
  async function testCors(){
    let response = await axios.get("http://localhost:8080/");
    let result = response.data;
    console.log(result);
  }

  testCors();
</script>

<template>
  
</template>

<style scoped>
</style>
