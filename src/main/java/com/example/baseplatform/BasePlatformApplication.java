/** 2.0 */
package com.example.baseplatform;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * basePlatform 应用入口。
 */
@SpringBootApplication
@MapperScan("com.example.baseplatform.repository.mapper")
public class BasePlatformApplication {
    /**
     * 启动 Spring Boot 应用。
     *
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        SpringApplication.run(BasePlatformApplication.class, args);
    }
}
