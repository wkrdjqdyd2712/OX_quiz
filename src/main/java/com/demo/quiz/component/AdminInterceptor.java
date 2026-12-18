package com.demo.quiz.component;

import com.demo.quiz.dto.MemberDto;
import com.demo.quiz.entity.RoleType;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

//관리자 확인용 인터셉터
@Component
public class AdminInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {

        HttpSession session = request.getSession(false);
        // [수정] session == null 또는 member == null일 때 방지를 위해 로그인 페이지로
        MemberDto member = (session == null) ? null : (MemberDto) session.getAttribute("loginMember");
        if (member == null) {
            response.sendRedirect("/member/login");
            return false;
        }

        if (member.getRole() != RoleType.ADMIN) {
            response.sendRedirect("/");
            return false;
        }

        return true;
    }
}