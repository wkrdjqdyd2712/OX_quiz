
package com.demo.quiz.controller;

import com.demo.quiz.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

//관리자 회원 관리 기능 추가
@Controller
@RequiredArgsConstructor
@RequestMapping("/admin")
public class AdminController {

    private final MemberService service;

    // 관리자 퀴즈 관리 페이지
    @GetMapping("/quiz")
    public String quiz() {
        return "admin/quiz";
    }

    // 회원 목록
    @GetMapping("/members")
    public String members(Model model) {
        var list = service.findAll();
        System.out.println("members count = " + list.size());
        model.addAttribute("members", list);
        return "admin/member-list";
    }

    // 회원 승인
    @PostMapping("/member/approve")
    public String approve(String loginId) {
        service.approve(loginId);
        return "redirect:/admin/members";
    }

    // 회원 비밀번호 변경
    @PostMapping("/member/password")
    public String password(String loginId, String password) {
        service.update(loginId, password);
        return "redirect:/admin/members";
    }
}
