package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    // 주소창에 localhost:8081/dashboard 를 치면 실행됩니다
    @GetMapping("dashboard")
    public String dashboard() {
        // templates/dashboard.html 화면을 보여 줍니다
        return "dashboard";
    }
}
