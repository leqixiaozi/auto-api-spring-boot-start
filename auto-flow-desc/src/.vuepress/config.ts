import {defineUserConfig} from "vuepress";
import theme from "./theme.js";
import head from './config/head.js';
export default defineUserConfig({
    base: '/auto-api-desc',
    head,
    dest: "./dist",
    author: {
        name: "",
        url: "",
        email: "906886111@qq.com",
    },
    locales: {
        "/": {
            lang: "zh-CN",
            title: "拱匠",
            description: "拱匠 API 系统 的文档说明",
        },
        "/en/": {
            lang: "en-US",
            title: "Gong Jiang",
            description: "a docs for Gong Jiang system",
        },
    },
    theme,
    shouldPrefetch: false,
});
