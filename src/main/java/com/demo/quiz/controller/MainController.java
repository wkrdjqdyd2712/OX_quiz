package com.demo.quiz.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {
    // [수정] @GetMapping("/")  및 templates/index.html과 이름 일치시킴
    @GetMapping("/")
    public String mainPage() {
        return "index";
    }
}