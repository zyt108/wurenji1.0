/** 2.0 */
package com.example.baseplatform.config;

import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.authc.AuthenticationInfo;
import org.apache.shiro.authc.AuthenticationToken;
import org.apache.shiro.authc.SimpleAuthenticationInfo;
import org.apache.shiro.authc.UsernamePasswordToken;
import org.apache.shiro.authz.AuthorizationInfo;
import org.apache.shiro.authz.SimpleAuthorizationInfo;
import org.apache.shiro.realm.AuthorizingRealm;
import org.apache.shiro.subject.PrincipalCollection;

/**
 * 最小 Shiro Realm，参考 RuoYi 风格内置账号。
 */
public class BasePlatformRealm extends AuthorizingRealm {

    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_PASSWORD = "admin123";
    private static final String OPERATOR_USERNAME = "operator";
    private static final String OPERATOR_PASSWORD = "operator123";

    @Override
    protected AuthorizationInfo doGetAuthorizationInfo(PrincipalCollection principals) {
        SimpleAuthorizationInfo info = new SimpleAuthorizationInfo();
        String username = (String) principals.getPrimaryPrincipal();
        if (ADMIN_USERNAME.equals(username)) {
            info.addRole("admin");
        }
        else {
            info.addRole("operator");
        }
        return info;
    }

    @Override
    protected AuthenticationInfo doGetAuthenticationInfo(AuthenticationToken token)
            throws AuthenticationException {
        UsernamePasswordToken upToken = (UsernamePasswordToken) token;
        String username = upToken.getUsername();
        String password = String.valueOf(upToken.getPassword());
        if (ADMIN_USERNAME.equals(username) && ADMIN_PASSWORD.equals(password)) {
            return new SimpleAuthenticationInfo(username, ADMIN_PASSWORD, getName());
        }
        if (OPERATOR_USERNAME.equals(username) && OPERATOR_PASSWORD.equals(password)) {
            return new SimpleAuthenticationInfo(username, OPERATOR_PASSWORD, getName());
        }
        throw new AuthenticationException("用户名或密码错误");
    }
}
