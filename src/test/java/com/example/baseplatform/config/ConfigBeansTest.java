/** 2.0 */
package com.example.baseplatform.config;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;

import org.junit.jupiter.api.Test;
import org.mybatis.spring.boot.autoconfigure.ConfigurationCustomizer;

import com.alibaba.druid.pool.DruidDataSource;

class ConfigBeansTest {

    @Test
    void should_create_mybatis_customizer() {
        MybatisConfig config = new MybatisConfig();
        ConfigurationCustomizer customizer = config.mybatisConfigurationCustomizer();
        assertNotNull(customizer);
    }

    @Test
    void should_create_web_mvc_config() {
        WebMvcConfig config = new WebMvcConfig();
        assertNotNull(config);
    }

    @Test
    void should_skip_migrate_when_not_sqlite_profile() throws Exception {
        DruidDataSource dataSource = mock(DruidDataSource.class);
        SqliteUavCodeUniqueMigrator migrator = new SqliteUavCodeUniqueMigrator(dataSource, "mysql");
        migrator.migrate();
    }

    @Test
    void should_create_authorization_advisor() {
        ShiroConfig config = new ShiroConfig();
        assertNotNull(config.authorizationAttributeSourceAdvisor(config.securityManager()));
    }
}
