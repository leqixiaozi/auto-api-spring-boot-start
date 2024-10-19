package com.collapse.union.gitee.auto.core.codeHelper.task;


import com.collapse.union.gitee.auto.core.codeHelper.entity.TableColumn;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * @description: 抽象任务
 * @author: cong.pu
 * @create: 2024-08-20 13:52
 **/
@Data
@Slf4j
public abstract class AbstractGenerateTask implements GenerateTask {

    /**
     * 作者
     */
    private String author;

    /**
     * 原表名
     */
    private String tableName;

    /**
     * 实体类名
     */
    private String changeTableName;

    public String getChangeTableName() {
        if (StringUtils.isNotBlank(changeTableName)) {
            return changeTableName;
        } else {
            return replaceUnderLineAndUpperCase(tableName.toLowerCase());
        }
    }

    /**
     * 表描述
     */
    private String tableAnnotation;

    private String providerName;

    private String persistenceName;

    /**
     * 模块路径
     */
    private String modulePath;

    private String businessPackageFolder;

    private String tableId;
    private String tableIdUpper;

    public String getTableId() {
        if (StringUtils.isBlank(tableId)) {
            setTableIdInfo();
        }
        return tableId;
    }

    /**
     * 数据源连接
     */
    private Connection connection;

    private String workSpace = System.getProperty("user.dir");

    public AbstractGenerateTask(String author, String tableName, String changeTableName,
                                String tableAnnotation, String providerName, String persistenceName,
                                String modulePath, String businessPackageFolder, Connection connection) {
        this.author = author;
        this.tableName = tableName;
        this.changeTableName = changeTableName;
        this.tableAnnotation = tableAnnotation;
        this.providerName = providerName;
        this.persistenceName = persistenceName;
        this.modulePath = modulePath;
        this.businessPackageFolder = businessPackageFolder;
        this.connection = connection;
    }

    public List<TableColumn> getTableFiledList() {
        List<TableColumn> columnClassList = new ArrayList<>();
        TableColumn columnClass = null;
        try {
            DatabaseMetaData databaseMetaData = connection.getMetaData();
            ResultSet rs = databaseMetaData.getColumns(connection.getCatalog(), connection.getSchema(), tableName, null);
            if (StringUtils.isBlank(tableId)) {
                setTableIdInfo();
            }
            while (rs.next()) {
                columnClass = new TableColumn();
                //获取字段名称
                columnClass.setColumnName(rs.getString("COLUMN_NAME"));
                //获取字段类型
                columnClass.setColumnType(rs.getString("TYPE_NAME").toLowerCase());
                //转换字段名称，如 sys_name 变成 SysName
                columnClass.setChangeColumnName(replaceUnderLineAndUpperCase(rs.getString("COLUMN_NAME").toLowerCase()));
                //字段在数据库的注释
                columnClass.setColumnComment(rs.getString("REMARKS"));
                if (tableId.equals(columnClass.getColumnName())) {
                    columnClass.setIsId(true);
                } else {
                    columnClass.setIsId(false);
                }
                //没有列的注释
                if (StringUtils.isBlank(columnClass.getColumnComment())) {
                    throw new RuntimeException("列的注释为空！" + columnClass.getColumnName());
                }
                columnClassList.add(columnClass);
            }
        } catch (Exception e) {
            log.error("获取表字段信息失败", e);
            throw new RuntimeException("查询字段信息失败");
        }
        if (columnClassList.size() == 0) {
            throw new RuntimeException("查询字段信息失败");
        }
        return columnClassList;
    }


    /**
     * 获取表的主键信息
     */
    public void setTableIdInfo() {
        try {
            DatabaseMetaData databaseMetaData = connection.getMetaData();
            ResultSet rs = databaseMetaData.getPrimaryKeys(connection.getCatalog(), connection.getSchema(), tableName);
            while (rs.next()) {
                tableId = rs.getString("COLUMN_NAME");
                tableIdUpper = replaceUnderLineAndUpperCase(tableId);
                log.info(tableName + "表主键：" + tableId);
                break;
            }
        } catch (SQLException e) {
            log.error("获取表获取主键失败", e);
        }
        if (StringUtils.isBlank(tableId)) {
            throw new RuntimeException("不存在主键信息，请添加主键");
        }
    }


    /**
     * 获取表的注释
     */
    public String getTableComment() {
        if (StringUtils.isNotBlank(tableAnnotation)) {
            return tableAnnotation;
        }
        String tableNameComment = "";
        try {
            DatabaseMetaData databaseMetaData = connection.getMetaData();
            String[] types = {"TABLE", "VIEW"};
            ResultSet rs = databaseMetaData.getTables(connection.getCatalog(), connection.getSchema(), tableName, types);
            while (rs.next()) {
                tableNameComment = rs.getString("REMARKS");
                if (StringUtils.isBlank(tableAnnotation)) {
                    tableAnnotation = tableNameComment;
                }
                log.info(tableName + "表注释：" + tableNameComment);
                break;
            }
            // 没有表的注释
            if (StringUtils.isBlank(tableAnnotation)) {
                throw new RuntimeException("表注释和描述都为空！");
            }
        } catch (SQLException e) {
            log.error("获取表注释失败", e);
        }
        return tableNameComment;
    }

    /**
     * _转化为驼峰
     *
     * @param str
     * @return
     */
    public String replaceUnderLineAndUpperCase(String str) {
        StringBuffer sb = new StringBuffer();
        sb.append(str);
        int count = sb.indexOf("_");
        while (count != 0) {
            int num = sb.indexOf("_", count);
            count = num + 1;
            if (num != -1) {
                char ss = sb.charAt(count);
                char ia = (char) (ss - 32);
                sb.replace(count, count + 1, ia + "");
            }
        }
        String result = sb.toString().replaceAll("_", "");
        return StringUtils.capitalize(result);
    }


    /**
     * 如果目录不存在，则新建目录
     *
     * @param mapperFile
     */
    public void mkdirByParentFile(File mapperFile) {
        //判断父目录路径是否存在，即test.txt前的
        try {
            if (mapperFile.exists()) {
                log.info("该文件已存在将覆盖,path：" + mapperFile.getPath());
            }
            //不存在则创建父目录
            if (!mapperFile.getParentFile().exists()) {
                mapperFile.getParentFile().mkdirs();
                mapperFile.createNewFile();
            }
            if (!mapperFile.getParentFile().getParentFile().exists()) {
                mapperFile.getParentFile().getParentFile().mkdirs();
            }
        } catch (IOException e) {
            log.error("创建目录失败", e);
        }
    }

    public String getOtherImport(List<TableColumn> columnClassList) {
        StringBuffer entityOtherImport = new StringBuffer();
        for (TableColumn tableColumn : columnClassList) {
            String columnType = tableColumn.getColumnType();
            if ("date".equals(columnType) || "timestamp".equals(columnType)) {
                entityOtherImport.append("import java.util.Date;\n");
            }
            if ("numeric".equals(columnType) || "decimal".equals(columnType)) {
                entityOtherImport.append("import java.math.BigDecimal;\n");
            }
        }
        return entityOtherImport.toString();
    }

    @Override
    public Map<String, Object> initData() {
        Map<String, Object> dataMap = new HashMap<>(32);
        dataMap.put("tableName", tableName);
        dataMap.put("tableNameComment", getTableComment());
        dataMap.put("changeTableName", getChangeTableName());
        dataMap.put("modelPath", modulePath);
        dataMap.put("author", author);
        dataMap.put("businessPackageFolder", businessPackageFolder);

        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
        String nowTime = df.format(new Date());
        dataMap.put("date", nowTime);
        dataMap.put("tableAnnotation", tableAnnotation);
        dataMap.put("baseUrl", "${baseUrl}");
        dataMap.put("pageNum", "${option.pageNum}");
        dataMap.put("pageSize", "${option.pageSize}");
        dataMap.put("optionId", "${option.id}");
        return dataMap;
    }
}
