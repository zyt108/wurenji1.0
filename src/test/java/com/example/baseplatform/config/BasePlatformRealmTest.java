/** 2.0 */
package com.example.baseplatform.config;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.authc.UsernamePasswordToken;
import org.junit.jupiter.api.Test;

class BasePlatformRealmTest {

    @Test
    void should_authenticate_admin_user() {
        BasePlatformRealm realm = new BasePlatformRealm();
        UsernamePasswordToken token = new UsernamePasswordToken("admin", "admin123");

        assertNotNull(realm.getAuthenticationInfo(token));
    }

    @Test
    void should_reject_invalid_user() {
        BasePlatformRealm realm = new BasePlatformRealm();
        UsernamePasswordToken token = new UsernamePasswordToken("bad", "bad");

        assertThrows(AuthenticationException.class, () -> realm.getAuthenticationInfo(token));
    }

    @Test
    void should_authenticate_operator_user() {
        BasePlatformRealm realm = new BasePlatformRealm();
        UsernamePasswordToken token = new UsernamePasswordToken("operator", "operator123");

        assertNotNull(realm.getAuthenticationInfo(token));
    }
}
