package com.collapse.union.gitee.auto.core.codeHelper;

import cn.hutool.core.lang.Assert;
import com.collapse.union.gitee.auto.core.codeHelper.task.*;
import lombok.Data;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * @author pucong
 * @description: 自动生成代码工具
 * @create 2024-8-20
 */
@Data
public class CodeGenerate {

    private static Logger logger = LoggerFactory.getLogger(CodeGenerate.class);

    public static void main(String[] args) {
        String[] tables = new String[]{
                "api_instance",
                "api_instance_node",
                "api_instance_node_params",
                "api_instance_node_relation",
        };
        for (String table : tables) {
            CodeGenerate codeGenerate = new CodeGenerate();
            // 数据源信息
            codeGenerate.setUrl("jdbc:postgresql://192.168.1.4:5432/test?currentSchema=auto_api&useUnicode=true&characterEncoding=UTF-8&allowMultiQueries=true");
            codeGenerate.setDriver("org.postgresql.Driver");
            codeGenerate.setUsername("postgres");
            codeGenerate.setPassword("postgres");
            // 业务模块信息
            codeGenerate.setAuthor("pucong");
            codeGenerate.setPersistenceName("auto-persistence");
            codeGenerate.setProviderName("auto-provider");
            //设置模块路径
            codeGenerate.setModulePath("com.collapse.union.gitee.auto");
            codeGenerate.setBusinessPackageFolder("log");
            //设置表名称
            codeGenerate.setTableName(table);
            //设置实体类名称，不设置则自动生成
            codeGenerate.setChangeTableName("");
            //设置实体类注释，不设置则查询表描述
            codeGenerate.setTableAnnotation("");
            //生成实体类
            codeGenerate.setRunEntity(true);
            codeGenerate.setRunEntityPo(true);
            //生成控制层
            codeGenerate.setRunController(true);
            //生成mapper
            codeGenerate.setRunMapper(true);
            //生成业务层
            codeGenerate.setRunService(true);
            codeGenerate.setRunServicePo(true);
            //生成转换器
            codeGenerate.setRunBeanConvert(true);

            //开始生成
            codeGenerate.generate();
        }
    }

    /**
     * 作者
     */
    private String author = "yuan";

    /**
     * 原表名
     */
    private String tableName;

    /**
     * 实体类名
     */
    private String changeTableName;


    /**
     * 不填则使用表注释
     */
    private String tableAnnotation;

    /**
     * 模块路径
     */
    private String modulePath;

    private String businessPackageFolder;

    private String providerName;

    private String persistenceName;


    /**
     * 执行生成控制层
     */
    private Boolean runController = true;

    /**
     * 执行生成业务层  应用层
     */
    private Boolean runService = true;

    /**
     * 持久层service
     */
    private Boolean runServicePo = true;

    /**
     * 执行生成mapper层
     */
    private Boolean runMapper = true;

    /**
     * 执行生成实体层
     */
    private Boolean runEntity = true;

    /**
     * PO类
     */
    private Boolean runEntityPo = true;

    /**
     * 执行生成转换器
     */
    private Boolean runBeanConvert = true;

    /**
     * 数据库连接
     */
    private String url;
    private String username;
    private String password;
    private String driver;

    private Connection getConnection() throws Exception {
        Class.forName(driver);
        Connection connection = DriverManager.getConnection(url, username, password);
        return connection;
    }

    public void generate() {
        Assert.notBlank(url, "数据库连接不能为空");
        Assert.notBlank(username, "数据库用户名不能为空");
        Assert.notBlank(password, "数据库密码不能为空");
        Assert.notBlank(driver, "数据库驱动不能为空");
        Assert.notBlank(tableName, "表名不能为空");
        Assert.notBlank(modulePath, "模块路径不能为空");
        Assert.notBlank(businessPackageFolder, "业务包路径不能为空");
        Assert.notBlank(providerName, "providerName 不能为空");
        Assert.notBlank(persistenceName, "persistenceName 不能为空");
        Assert.notBlank(author, "作者不能为空");

        logger.info("开始执行自动生成工具");
        Connection connection = null;
        Statement statement = null;
        try {
            //获取数据库连接
            connection = getConnection();
            logger.info("获取数据库连接成功");
            statement = connection.createStatement();
            //获取列注释中枚举类信息
            if (runEntityPo) {
                //生成 po 文件
                PoGenerateTask.generateInstance(this, connection);
            }
            if (runEntity) {
                // 生成vo文件
                VoGenerateTask.generateInstance(this, connection);
                // 生成dto文件
                AddDtoGenerateTask.generateInstance(this, connection);
                UpdateDtoGenerateTask.generateInstance(this, connection);
                // 生成qo文件
                QoGenerateTask.generateInstance(this, connection);
            }
            //生成Mapper文件
            if (runMapper) {
                MapperGenerateTask.generateInstance(this, connection);
                //生成Mapper xml文件
                MapperXmlGenerateTask.generateInstance(this, connection);
            }
            //生成持久层 service接口类
            if (runServicePo) {
                PoServiceGenerateTask.generateInstance(this, connection);
                PoServiceImplGenerateTask.generateInstance(this, connection);
            }
            //生成应用层 service接口类
            if (runService) {
                ManagerGenerateTask.generateInstance(this, connection);
            }
            //生成Controller层文件
            if (runController) {
                ControllerGenerateTask.generateInstance(this, connection);
            }
            //生成runBeanConvert文件
            if (runBeanConvert) {
                CoverGenerateTask.generateInstance(this, connection);
            }
        } catch (Exception e) {
            logger.error("生成文件失败", e);
            throw new RuntimeException(e);
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
                if (statement != null) {
                    statement.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
                logger.error("关闭失败");
            }
        }
        logger.info("执行结束！");
    }
}
