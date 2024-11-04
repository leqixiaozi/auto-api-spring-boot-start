import {navbar} from "vuepress-theme-hope";

export const enNavbar = navbar([
    "/en/",
    {
        text: "Guide",
        icon: "signs-post",
        link: "/en/start/",
    },
    {
        text: "Operating Manual",
        icon: "book",
        link: "/en/guide/",
    },
    {
        text: "Advanced usage",
        icon: "gears",
        link: "/en/advanced/",
    },
    "/en/issue/",
    "/en/community/",
    {
        text: "PPT",
        icon: "person-chalkboard",
        link: "/en/slides",
    },
]);
