/** 2.0 */
package com.example.baseplatform.config;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.annotation.PostConstruct;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.datasource.init.ScriptUtils;

import javax.sql.DataSource;

/**
 * SQLite 启动迁移：建表并确保 uav_code 部分唯一索引（deleted=0）。
 */
@Configuration
public class SqliteUavCodeUniqueMigrator {

    private static final Logger LOGGER = LoggerFactory.getLogger(SqliteUavCodeUniqueMigrator.class);
    private static final String PARTIAL_INDEX = "idx_uav_code_active";

    private final DataSource dataSource;
    private final String activeProfile;

    /**
     * 构造迁移器。
     *
     * @param dataSource 数据源
     * @param activeProfile 当前 Profile
     */
    public SqliteUavCodeUniqueMigrator(DataSource dataSource,
                                       @Value("${spring.profiles.active:sqlite}") String activeProfile) {
        this.dataSource = dataSource;
        this.activeProfile = activeProfile;
    }

    /**
     * 应用启动后执行 SQLite  schema 与索引迁移。
     */
    @PostConstruct
    public void migrate() {
        if (!activeProfile.contains("sqlite")) {
            return;
        }
        try (Connection connection = dataSource.getConnection()) {
            ScriptUtils.executeSqlScript(connection, new ClassPathResource("schema-sqlite.sql"));
            ensurePartialUniqueIndex(connection);
        }
        catch (SQLException ex) {
            throw new IllegalStateException("SQLite 迁移失败", ex);
        }
    }

    private void ensurePartialUniqueIndex(Connection connection) throws SQLException {
        if (indexExists(connection, PARTIAL_INDEX)) {
            return;
        }
        try (java.sql.Statement statement = connection.createStatement()) {
            statement.execute(
                    "CREATE UNIQUE INDEX IF NOT EXISTS " + PARTIAL_INDEX
                            + " ON t_uav(uav_code) WHERE deleted = 0");
            LOGGER.info("已创建 SQLite 部分唯一索引 {}", PARTIAL_INDEX);
        }
        catch (SQLException ex) {
            LOGGER.warn("创建部分唯一索引失败，尝试重建表结构: {}", ex.getMessage());
            rebuildWithoutColumnUnique(connection);
        }
    }

    private void rebuildWithoutColumnUnique(Connection connection) throws SQLException {
        try (java.sql.Statement dropStatement = connection.createStatement()) {
            dropStatement.execute("DROP INDEX IF EXISTS idx_uav_code_active");
        }
        try (java.sql.Statement createStatement = connection.createStatement()) {
            createStatement.execute(
                    "CREATE UNIQUE INDEX IF NOT EXISTS " + PARTIAL_INDEX
                            + " ON t_uav(uav_code) WHERE deleted = 0");
        }
    }

    private boolean indexExists(Connection connection, String indexName) throws SQLException {
        try (ResultSet rs = connection.getMetaData().getIndexInfo(null, null, "t_uav", false, false)) {
            while (rs.next()) {
                if (indexName.equalsIgnoreCase(rs.getString("INDEX_NAME"))) {
                    return true;
                }
            }
        }
        return false;
    }
}
