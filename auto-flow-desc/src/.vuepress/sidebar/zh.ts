import {sidebar} from "vuepress-theme-hope";

export const zhSidebar = sidebar({
    "/start/": "structure",
    "/guide/": [
        '',
        {
            text: '项目',
            icon: 'signs-post',
            prefix: 'project/',
            children: [
                '01create.md',
                '02global.md',
                '03aop.md',
                '04start-stop.md',
                '05log.md',
                '06delete.md',
                '06download.md',
            ],
        },
        {
            text: '服务',
            prefix: 'service/',
            icon: 'server',
            children: [
                '01create.md',
                '02design.md',
                '03start-stop.md',
                '04log.md',
                '05delete.md',
            ],
        },
    ],
    "/advanced/": "structure",
    "/issue/": "structure",
    "/community/": "structure",
});
