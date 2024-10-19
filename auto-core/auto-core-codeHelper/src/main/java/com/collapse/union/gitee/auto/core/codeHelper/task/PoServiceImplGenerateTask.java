package com.collapse.union.gitee.auto.core.codeHelper.task;


import com.collapse.union.gitee.auto.core.codeHelper.CodeGenerate;
import com.collapse.union.gitee.auto.core.codeHelper.util.FreeMarkerTemplateUtils;
import freemarker.template.Template;
import lombok.extern.slf4j.Slf4j;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.util.Map;

/**
 * @description: PO类生成器
 * @author: cong.pu
 * @create: 2024-08-20 13:59
 **/
@Slf4j
public class PoServiceImplGenerateTask extends AbstractGenerateTask {

    private PoServiceImplGenerateTask(String author, String tableName, String changeTableName,
                                      String tableAnnotation, String providerName, String persistenceName,
                                      String modulePath, String businessPackageFolder, Connection connection) {
        super(author, tableName, changeTableName, tableAnnotation, providerName, persistenceName, modulePath, businessPackageFolder, connection);
    }

    public static void generateInstance(CodeGenerate codeGenerate, Connection connection) {
        PoServiceImplGenerateTask task = new PoServiceImplGenerateTask(codeGenerate.getAuthor(), codeGenerate.getTableName(), codeGenerate.getChangeTableName(),
                codeGenerate.getTableAnnotation(), codeGenerate.getProviderName(), codeGenerate.getPersistenceName(),
                codeGenerate.getModulePath(), codeGenerate.getBusinessPackageFolder(), connection);
        task.generate();
    }

    @Override
    public Map<String, Object> initData() {
        Map<String, Object> dataMap = super.initData();

        String modulePathPoint = getModulePath().replace("/", ".");
        String entityPathPoint = getBusinessPackageFolder().replace("/", ".");
        String entityPackagePath = modulePathPoint + ".persistence.po." + entityPathPoint;
        dataMap.put("entityPackagePath", entityPackagePath);

        String mapperPackagePath = modulePathPoint + ".persistence.mapper." + getBusinessPackageFolder();
        dataMap.put("mapperPackagePath", mapperPackagePath);

        String servicePackagePath = modulePathPoint + ".persistence.repository." + getBusinessPackageFolder();
        dataMap.put("servicePackagePath", servicePackagePath);

        String businessPackagePath = modulePathPoint + ".persistence." + getBusinessPackageFolder();
        dataMap.put("businessPackagePath", businessPackagePath);

        return dataMap;
    }

    @Override
    public void generate() {
        String modulePath = getModulePath().replace(".", "//");
        log.info("-----------开始生成 PoService 文件------------");
        String suffix = "ServiceImpl.java";
        StringBuffer entityPath = new StringBuffer();
        entityPath.append(getWorkSpace())
                .append("//")
                .append(getPersistenceName())
                .append("//src//main//java//")
                .append(modulePath)
                .append("//persistence//repository//")
                .append(getBusinessPackageFolder())
                .append("//")
                .append(getChangeTableName())
                .append(suffix);
        String path = entityPath.toString();
        String templateName = "PoServiceImpl.ftl";
        log.info("生成 PoService 文件地址：" + path);
        File file = new File(path);
        //创建目录
        mkdirByParentFile(file);
        Map<String, Object> dataMap = initData();
        try {
            Template template = FreeMarkerTemplateUtils.getTemplate(templateName);
            FileOutputStream fos = new FileOutputStream(file);

            Writer out = new BufferedWriter(new OutputStreamWriter(fos, StandardCharsets.UTF_8), 10240);
            template.process(dataMap, out);
            //关闭流
            out.flush();
            out.close();
        } catch (Exception e) {
            log.error("生成 po 文件失败", e);
        }
    }
}
