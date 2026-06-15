/** 2.0 */
package com.example.baseplatform.config;

import java.time.LocalDateTime;

import org.apache.ibatis.type.LocalDateTimeTypeHandler;
import org.mybatis.spring.boot.autoconfigure.ConfigurationCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * MyBatis 配置。
 */
@Configuration
public class MybatisConfig {

    /**
     * 注册 JSR-310 类型处理器。
     *
     * @return ConfigurationCustomizer
     */
    @Bean
    public ConfigurationCustomizer mybatisConfigurationCustomizer() {
        return configuration -> configuration.getTypeHandlerRegistry()
                .register(LocalDateTime.class, LocalDateTimeTypeHandler.class);
    }
}
