import { RouteRecordRaw } from "vue-router";
import ExampleView from "@/views/ExampleView.vue";
import AdminView from "@/views/AdminView.vue";
import NoAuthView from "@/views/NoAuthView.vue";
import ACCESS_ENUM from "@/access/accessEnum";
import UserLayout from "@/layouts/UserLayout.vue";
import UserLoginView from "@/views/user/UserLoginView.vue";
import UserRegisterView from "@/views/user/UserRegisterView.vue";
import AddQuestionView from "@/views/question/AddQuestionView.vue";
import ManageQuestionView from "@/views/question/ManageQuestionView.vue";
import QuestionsView from "@/views/question/QuestionsView.vue";
import QuestionView from "@/views/question/QuestionView.vue";
import QuestionSubmitsView from "@/views/question/QuestionSubmitsView.vue";

export const routes: Array<RouteRecordRaw> = [
  /********用户**********************************************************************/
  {
    path: "/user",
    name: "用户",
    component: UserLayout,
    meta: {
      hideInMenu: "true",
    },
    //初次写介绍一下以便后续回看时理解
    // children这个里面的界面路由会在父级界面中的router-view里面显示
    children: [
      {
        path: "/user/login",
        name: "用户登录",
        component: UserLoginView,
      },
      {
        path: "/user/register",
        name: "用户注册",
        component: UserRegisterView,
      },
    ],
  },
  /********用户**********************************************************************/
  {
    path: "/",
    name: "主页",
    component: ExampleView,
  },
  /********题目部分**********************************************************************/
  {
    path: "/questions",
    name: "浏览题目",
    component: QuestionsView,
  },
  {
    path: "/question_submits",
    name: "浏览题目提交",
    component: QuestionSubmitsView,
  },
  {
    path: "/add/question",
    name: "创建题目",
    component: AddQuestionView,
    /*
    todo 添加权限控制
    meta: {
      access: ACCESS_ENUM.ADMIN,
    },*/
  },
  {
    path: "/view/question/:id",
    name: "在线做题",
    component: QuestionView,
    props: true, //告诉路由组件，将这个路由组件的params参数，将解析为props
    meta: {
      access: ACCESS_ENUM.USER, //登录用户才能访问
      hideInMenu: "true",
    },
  },
  {
    path: "/update/question",
    name: "修改题目",
    component: AddQuestionView,
    meta: {
      hideInMenu: "true",
    },
    /*
    todo 添加权限控制
    meta: {
          access: ACCESS_ENUM.ADMIN,
        },*/
  },
  {
    path: "/manage/question",
    name: "管理题目",
    component: ManageQuestionView,
    /*
    todo 添加权限控制
    meta: {
          access: ACCESS_ENUM.ADMIN,
        },*/
  },
  /********题目部分**********************************************************************/
  {
    path: "/noAuth",
    name: "无权限",
    component: NoAuthView,
    meta: {
      hideInMenu: "true",
    },
  },
  {
    path: "/admin",
    name: "管理员可见",
    component: AdminView,
    meta: {
      hideInMenu: true,
      access: ACCESS_ENUM.ADMIN,
    },
  },
  // {
  //   path: "/about",
  //   name: "关于我的",
  //   // route level code-splitting
  //   // this generates a separate chunk (about.[hash].js) for this route
  //   // which is lazy-loaded when the route is visited.
  //   component: () =>
  //     import(/* webpackChunkName: "about"*/ "@/views/AboutView.vue"),
  // },
];
