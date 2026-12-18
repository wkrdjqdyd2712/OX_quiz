package com.demo.quiz.component;

import com.demo.quiz.dto.MemberDto;
import com.demo.quiz.entity.MemberStatus;
import com.demo.quiz.service.MemberService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

//승인 회원 확인용
@Component
@RequiredArgsConstructor
public class ApprovedInterceptor implements HandlerInterceptor {

    private final MemberService service;

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {

        HttpSession session = request.getSession(false);
        // [수정] session == null 또는 loginMember == null일 때 로그인 페이지로
        MemberDto loginMember = (session == null) ? null : (MemberDto) session.getAttribute("loginMember");
        if (loginMember == null) {
            response.sendRedirect("/member/login");
            return false;
        }

        MemberDto member = service.findByLoginId(loginMember.getLoginId());

        if (member == null || member.getStatus() != MemberStatus.APPROVED) {
            response.sendRedirect("/member/my-page");
            return false;
        }

        return true;
    }
}