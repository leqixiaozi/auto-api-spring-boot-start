import { navbar } from "vuepress-theme-hope";

export const zhNavbar = navbar([
  "/",
  {
    text: "指南",
    icon: "signs-post",
    link: "/start/",
  },
  {
    text: "操作手册",
    icon: "book",
    link: "/guide/",
  },
  {
    text: "高级使用",
    icon: "gears",
    link: "/advanced/",
  },
  "/issue/",
  "/community/",
  {
    text: "PPT",
    icon: "person-chalkboard",
    link: "/slides",
  },
]);
