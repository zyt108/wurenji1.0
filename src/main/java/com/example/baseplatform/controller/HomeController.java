/** 2.0 */
package com.example.baseplatform.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * 首页重定向。
 */
@Controller
@Tag(name = "首页", description = "根路径跳转")
public class HomeController {

    /**
     * 根路径跳转登录页。
     *
     * @return 重定向登录
     */
    @GetMapping("/")
    @Operation(summary = "首页重定向")
    public String home() {
        return "redirect:/login";
    }
}
