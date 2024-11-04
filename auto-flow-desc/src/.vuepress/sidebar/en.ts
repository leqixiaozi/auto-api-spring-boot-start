import {sidebar} from "vuepress-theme-hope";

export const enSidebar = sidebar({
    "/en/start/": "structure",
    "/en/guide/": [
        '',
        {
            text: 'Project',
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
            text: 'Service',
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
    "/en/advanced/": "structure",
    "/en/issue/": "structure",
    "/en/community/": "structure",
});
