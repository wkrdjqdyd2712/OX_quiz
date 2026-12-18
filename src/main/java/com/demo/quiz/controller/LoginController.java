
package com.demo.quiz.controller;

import com.demo.quiz.dto.LoginDto;
import com.demo.quiz.dto.MemberDto;
import com.demo.quiz.entity.RoleType;
import com.demo.quiz.service.MemberService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
@RequestMapping("/member")
public class LoginController {

    private final MemberService service;

    // 회원가입 화면
    @GetMapping("/join")
    public String joinForm() {
        return "member/join";
    }

    // 회원가입 처리
    @PostMapping("/join")
    public String join(MemberDto dto, Model model) {

        boolean result = service.signup(dto);

        if (!result) {
            model.addAttribute("error", "이미 사용 중인 아이디입니다.");
            return "member/join";
        }

        return "redirect:/member/login";
    }

    // 로그인 화면
    @GetMapping("/login")
    public String loginForm() {
        return "member/login";
    }

    // 로그인 처리
    @PostMapping("/login")
    public String login(LoginDto dto,
                        HttpSession session,
                        RedirectAttributes redirectAttributes) {

        MemberDto member = service.login(dto);

        if (member == null) {
            redirectAttributes.addFlashAttribute(
                    "error", "아이디 또는 비밀번호가 틀렸습니다."
            );
            System.out.println("세션 회원: " + session.getAttribute("loginMember"));
            return "redirect:/member/login";
        }

        // 세션에는 비밀번호를 저장하지 않음
        member.setPassword(null);
        session.setAttribute("loginMember", member);
        session.setMaxInactiveInterval(60 * 5);

        if (member.getRole() == RoleType.ADMIN) {
            return "redirect:/";
        }

        return "redirect:/";
    }

    // 로그아웃
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }

    // 마이페이지
    @GetMapping("/my-page")
    public String myPage(HttpSession session, Model model) {

        MemberDto loginMember =
                (MemberDto) session.getAttribute("loginMember");

        MemberDto member = service.findByLoginId(loginMember.getLoginId());

        model.addAttribute("member", member);

        return "member/my-page";
    }

    // 비밀번호 변경
    @PostMapping("/password")
    public String password(String password,
                           String passwordConfirm,
                           HttpSession session,
                           RedirectAttributes redirectAttributes) {

        if (password == null || !password.equals(passwordConfirm)) {
            redirectAttributes.addFlashAttribute(
                    "error", "비밀번호가 일치하지 않습니다."
            );
            return "redirect:/member/my-page";
        }

        MemberDto loginMember =
                (MemberDto) session.getAttribute("loginMember");

        service.update(loginMember.getLoginId(), password);

        redirectAttributes.addFlashAttribute(
                "message", "비밀번호가 변경되었습니다."
        );

        return "redirect:/member/my-page";
    }
}
