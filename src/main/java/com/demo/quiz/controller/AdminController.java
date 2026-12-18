package com.demo.quiz.controller;

import com.demo.quiz.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin")
public class AdminController {

    private final MemberService service;

    // [수정] 퀴즈 풀기 뷰(admin/quiz) 대신 퀴즈 관리 목록(/quiz/list)으로 이동
    @GetMapping("/quiz")
    public String quiz() {
        return "redirect:/quiz/list";
    }

    @GetMapping("/members")
    public String members(org.springframework.ui.Model model) {
        model.addAttribute("members", service.findAll());
        return "admin/member-list";
    }

    @PostMapping("/member/approve")
    public String approve(@RequestParam("loginId") String loginId) {
        service.approve(loginId);
        return "redirect:/admin/members";
    }

    @PostMapping("/member/password")
    public String password(@RequestParam("loginId") String loginId,
                           @RequestParam("password") String password) {
        service.update(loginId, password);
        return "redirect:/admin/members";
    }
}