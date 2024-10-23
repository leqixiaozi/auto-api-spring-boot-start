package cc.autoapi.pucong.auto.flow.core.root.utils;

import cc.autoapi.pucong.auto.flow.core.root.exception.AutoFlowException;
import cc.autoapi.pucong.auto.flow.core.root.properties.AutoFlowDesignConfiguration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.sql.DataSource;
import java.sql.*;
import java.util.Map;

public class AutoFlowJdbcUtil {

    private static DataSource dataSource = null;
    private static final Logger LOG = LoggerFactory.getLogger(AutoFlowJdbcUtil.class);

    /**
     * 获取链接
     * 此方法会根据配置，判读使用指定数据源，还是IOC容器中已有的数据源
     *
     * @return 返回数据库连接
     */
    public static Connection getConn() {
        AutoFlowDesignConfiguration autoFlowDesignConfiguration = (AutoFlowDesignConfiguration) ApplicationContextUtil.getBean(AutoFlowDesignConfiguration.class);
        Connection connection = null;
        String url = autoFlowDesignConfiguration.getJdbcConfig().getUrl();
        String username = autoFlowDesignConfiguration.getJdbcConfig().getUsername();
        String password = autoFlowDesignConfiguration.getJdbcConfig().getPassword();

        try {
            // 如果不配置 jdbc 连接相关配置，代表使用项目数据源
            if (autoFlowDesignConfiguration.getJdbcConfig().isDefaultDataSource()) {
                String executeSql = "select count(0) from auto_flow_api_info";
                if (dataSource == null) {
                    Map<String, DataSource> dataSourceMap = ApplicationContextUtil.getBeansOfType(DataSource.class);
                    // 遍历数据源，多数据源场景下，判断哪个数据源有 liteflow 配置
                    for (Map.Entry<String, DataSource> entry : dataSourceMap.entrySet()) {
                        String dataSourceName = entry.getKey();
                        DataSource dataSource2 = entry.getValue();

                        if (checkConnectionCanExecuteSql(dataSource2.getConnection(), executeSql)) {
                            dataSource = dataSource2;
                            LOG.info("use dataSourceName[{}],has found liteflow config", dataSourceName);
                            break;
                        } else {
                            LOG.info("check dataSourceName[{}],but not has liteflow config", dataSourceName);
                        }
                    }
                }
                if (dataSource != null) {
                    connection = dataSource.getConnection();
                }
                if (connection == null) {
                    throw new AutoFlowException("can not found liteflow config in dataSources");
                }
            }
            // 如果配置 jdbc 连接相关配置,代表使用指定链接信息
            else {
                connection = DriverManager.getConnection(url, username, password);
            }

        } catch (Exception e) {
            throw new AutoFlowException(e.getMessage());
        }

        return connection;
    }

    /**
     * 判断连接是否可以执行指定 sql
     *
     * @param conn 连接
     * @param sql  执行 sql
     */
    private static boolean checkConnectionCanExecuteSql(Connection conn, String sql) {
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            stmt = conn.prepareStatement(sql, ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY);
            stmt.setFetchSize(1);
            rs = stmt.executeQuery();
            return true;
        } catch (Exception e) {
            return false;
        } finally {
            // 关闭连接
            close(conn, stmt, rs);
        }
    }

    /**
     * 关闭
     *
     * @param conn conn
     * @param rs   rs
     */
    public static void close(Connection conn, PreparedStatement stmt, ResultSet rs) {
        // 关闭结果集
        if (rs != null) {
            try {
                rs.close();
            } catch (SQLException e) {
                throw new AutoFlowException(e.getMessage());
            }
        }
        // 关闭 statement
        if (stmt != null) {
            try {
                stmt.close();
            } catch (SQLException e) {
                throw new AutoFlowException(e.getMessage());
            }
        }
        // 关闭连接
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                throw new AutoFlowException(e.getMessage());
            }
        }
    }

    /**
     * 关闭PreparedStatement
     *
     * @param ps
     */
    public static void closePreparedStatement(Statement ps) {
        try {
            if (ps != null) {
                ps.close();
            }
        } catch (Exception e) {
        }
    }

    /**
     * 关闭ResultSet
     *
     * @param rs
     */
    public static void closeResultSet(ResultSet rs) {
        try {
            if (rs != null) {
                rs.close();
            }
        } catch (Exception e) {
        }
    }
}
