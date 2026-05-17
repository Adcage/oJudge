<template>
  <div id="QuestionsView">
    <a-form :model="searchParams" layout="inline">
      <a-form-item field="name" label="名称" style="min-width: 280px">
        <a-input v-model="searchParams.title" placeholder="请输入名称" />
      </a-form-item>
      <a-form-item field="tags" label="标签" style="min-width: 280px">
        <a-input-tag v-model="searchParams.tags" placeholder="请输入题目标签" />
      </a-form-item>
      <a-form-item>
        <a-button type="primary" @click="handleSearch">
          <icon-search />
          搜索
        </a-button>
      </a-form-item>
    </a-form>
    <a-divider size="0" />
    <!---------------题目表格------------------------------>
    <a-table
      :columns="columns"
      :data="dataList"
      :pagination="{
        showTotal: true,
        pageSize: searchParams.pageSize,
        current: searchParams.current,
        total,
      }"
      page-position="bottom"
      @page-change="handlePageChange"
      @page-size-change="handlePageSizeChange"
    >
      <!-- 自定义空状态 -->
      <template #empty>
        <div style="text-align: center; padding: 40px">
          <img
            src="@/assets/background3.png"
            alt="Empty Data"
            style="width: 100px"
          />
          <p style="color: #999">暂无数据，请尝试其他筛选条件。</p>
        </div>
      </template>
      <!---------------题目内容单元格------------------------------>
      <template #content="{ record }">
        <label @click="currentModal = record">
          {{ record.content }}
        </label>
        <a-modal
          title="题目内容"
          :visible="currentModal"
          @ok="currentModal = 0"
          @cancel="currentModal = 0"
          status="info"
          hide-cancel
          :mask-closable="true"
          :mask-style="{
            background: 'rgba(180,180,180,0.04)',
          }"
        >
          <MdEditor :value="record.content" :mode="'preview'"></MdEditor>
        </a-modal>
      </template>
      <!---------------标签------------------------------>
      <template #tags="{ record }">
        <a-space>
          <a-tag v-for="(tag, index) in record.tags" :key="index" color="blue"
            >{{ tag }}
          </a-tag>
        </a-space>
      </template>
      <!---------------通过率------------------------------>
      <template #acceptanceRate="{ record }">
        <a-space>
          <a-progress
            width="40px"
            :color="{
              '25%': 'rgb(var(--danger-6))',
              '60%': 'rgb(var(--primary-6))',
              '100%': 'rgb(var(--success-6))',
            }"
            size="large"
            :percent="
              (record.submitNum === 0
                ? 0
                : record.acceptedNum / record.submitNum
              ).toFixed(3)
            "
          />
          <label> ( {{ record.acceptedNum }} / {{ record.submitNum }} ) </label>
        </a-space>
      </template>
      <!---------------创建时间------------------------------>
      <template #createTime="{ record }">
        {{ moment(record.createTime).format("YYYY-MM-DD") }}
      </template>
      <!---------------操作------------------------------>
      <template #option="{ record }">
        <a-space>
          <a-button type="primary" @click="doQuestionPage(record)"
            >做题
          </a-button>
        </a-space>
      </template>
    </a-table>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref, watchEffect } from "vue";
import { Modal } from "@arco-design/web-vue";
import {
  Question,
  QuestionControllerService,
  QuestionQueryRequest,
} from "../../../api";
import message from "@arco-design/web-vue/es/message";
import { useRouter } from "vue-router";
import MdEditor from "@/components/MdEditor.vue";
import moment from "moment";

const dataList = ref([]);
const total = ref(0);
const searchParams = ref<QuestionQueryRequest>({
  current: 1,
  pageSize: 10,
  title: "",
  tags: [],
});
const $modal = Modal;
const columns = [
  {
    title: "题号",
    dataIndex: "id",
    ellipsis: true,
    tooltip: { position: "bottom" },
  },
  {
    title: "标题",
    dataIndex: "title",
  },
  {
    title: "标签",
    dataIndex: "tags",
    slotName: "tags",
  },
  {
    title: "通过率",
    slotName: "acceptanceRate",
  },
  {
    title: "创建时间",
    dataIndex: "createTime",
    slotName: "createTime",
  },
  {
    title: "操作",
    slotName: "option",
  },
];
const router = useRouter();
const currentModal = ref(0);
/**
 * 加载数据
 */
const loadData = async () => {
  const rs = await QuestionControllerService.listQuestionVoByPageUsingPost(
    searchParams.value
  );
  if (rs.code === 0) {
    dataList.value = rs.data.records;
    total.value = rs.data.total;
  } else {
    message.error("获取加载失败" + rs.message);
  }
};

/**
 * 修改
 * @param question
 */
const doQuestionPage = (question: Question) => {
  router.push({
    path: `/view/question/${question.id}`,
  });
};

/**
 * 处理页面更换
 * @param current
 */
const handlePageChange = (current: number) => {
  searchParams.value.current = current;
};
/**
 * 修改页内数量大小
 * @param size
 */
const handlePageSizeChange = (size: number) => {
  searchParams.value.pageSize = size;
};
/**
 * 处理搜索
 */
const handleSearch = () => {
  searchParams.value = {
    ...searchParams.value,
    current: 1,
  }; //重置当前页
};

/**
 * 页面加载时触发数据加载
 */
onMounted(() => {
  console.log();
});

/**
 * 监听searchParam的变化,改变时触发页面的数据加载
 */
watchEffect(() => {
  let { current } = searchParams.value; //显式调用变量,使监控能够识别到
  loadData();
});
</script>

<style scoped>
#QuestionsView {
  width: 1280px;
  margin: 0 auto;
}
</style>
