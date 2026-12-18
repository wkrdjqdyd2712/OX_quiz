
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
        MemberDto member = (MemberDto) session.getAttribute("loginMember");

        if (member.getRole() != RoleType.ADMIN) {
            response.sendRedirect("/");
            return false;
        }

        return true;
    }
}
