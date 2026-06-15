/** 2.0 */
package com.example.baseplatform.controller;

import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.authc.UsernamePasswordToken;
import org.apache.shiro.subject.Subject;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * 登录控制器。
 */
@Controller
@Tag(name = "登录", description = "Shiro 登录页")
public class LoginController {

    /**
     * 显示登录页。
     *
     * @return 登录模板
     */
    @GetMapping("/login")
    @Operation(summary = "登录页")
    public String loginPage() {
        return "login";
    }

    /**
     * 处理登录提交。
     *
     * @param username 用户名
     * @param password 密码
     * @param model    模型
     * @return 重定向或登录页
     */
    @PostMapping(value = "/login/page", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Operation(summary = "提交登录")
    public String doLogin(@RequestParam("username") String username,
                          @RequestParam("password") String password,
                          Model model) {
        Subject subject = SecurityUtils.getSubject();
        try {
            subject.login(new UsernamePasswordToken(username, password));
            return "redirect:/drones";
        }
        catch (AuthenticationException ex) {
            model.addAttribute("loginError", "用户名或密码错误");
            return "login";
        }
    }

    /**
     * 退出登录。
     *
     * @return 重定向登录页
     */
    @PostMapping("/logout")
    @Operation(summary = "退出登录")
    public String logout() {
        Subject subject = SecurityUtils.getSubject();
        if (subject.isAuthenticated()) {
            subject.logout();
        }
        return "redirect:/login";
    }
}
