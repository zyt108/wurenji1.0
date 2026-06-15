/** 2.0 */
package com.example.baseplatform.config;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.apache.shiro.mgt.SecurityManager;
import org.apache.shiro.spring.web.ShiroFilterFactoryBean;
import org.junit.jupiter.api.Test;

class ShiroConfigTest {

    @Test
    void should_create_shiro_beans() {
        ShiroConfig config = new ShiroConfig();
        SecurityManager securityManager = config.securityManager();
        ShiroFilterFactoryBean factoryBean = config.shiroFilterFactoryBean(securityManager);

        assertNotNull(securityManager);
        assertNotNull(factoryBean.getFilterChainDefinitionMap());
    }
}
