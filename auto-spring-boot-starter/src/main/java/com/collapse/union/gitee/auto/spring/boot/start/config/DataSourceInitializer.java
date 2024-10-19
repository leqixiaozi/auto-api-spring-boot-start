package com.collapse.union.gitee.auto.spring.boot.start.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.EncodedResource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.jdbc.datasource.init.ScriptUtils;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;
import java.util.Map;

@Configuration
@Slf4j
public class DataSourceInitializer {

    @Autowired
    private DataSource dataSource;

    @Value("classpath:sql/pg/ddl.sql")
    private Resource pgDdl;

    @Value("classpath:sql/pg/dml.sql")
    private Resource pgDml;

    @Value("classpath:sql/mysql/ddl.sql")
    private Resource mysqlDdl;

    @Value("classpath:sql/mysql/dml.sql")
    private Resource mysqlDml;

    public void startDbInitializer() {
        JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
        try {
            Map map = jdbcTemplate.queryForMap("select count(1) from sys_user");
        } catch (Exception e) {
            Connection conn = null;
            DatabaseMetaData metaData = null;
            try {
                conn = dataSource.getConnection();
                metaData = conn.getMetaData();
                String productName = metaData.getDatabaseProductName();
                productName = productName.toLowerCase();
                // 报错,表不存在,初次导入，则执行相关脚本
                if ("mysql".equals(productName)) {
                    initSql(mysqlDdl);
                    initSql(mysqlDml);
                } else if ("postgresql".equals(productName)) {
                    initSql(pgDdl);
                    initSql(pgDml);
                } else {
                    initSql(pgDdl);
                    initSql(pgDml);
                }
            } catch (Exception e1) {
                log.warn("---------->数据源类型，获取失败-->:", e);
            } finally {
                try {
                    if (conn != null) {
                        conn.close();
                    }
                } catch (SQLException e1) {
                }
            }
        }
    }

    private void initSql(Resource resource) {
        log.info("---------->初始化脚本，开始执行-->:" + resource.getFilename());
        try {
            Connection conn = DataSourceUtils.getConnection(dataSource);
            EncodedResource er = new EncodedResource(resource, "utf-8");
            ScriptUtils.executeSqlScript(conn, er);
            log.warn("---------->初始化脚本，执行完成-->:" + resource.getFilename());
        } catch (Exception e) {
            log.warn("---------->初始化脚本，执行失败-->:", e);
        }
    }
}
