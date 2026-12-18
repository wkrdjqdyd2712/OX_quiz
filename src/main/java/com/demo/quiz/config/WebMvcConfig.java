
package com.demo.quiz.config;

import com.demo.quiz.component.AdminInterceptor;
import com.demo.quiz.component.ApprovedInterceptor;
import com.demo.quiz.component.MyInterceptor;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@RequiredArgsConstructor
public class WebMvcConfig implements WebMvcConfigurer {

    private final MyInterceptor myInterceptor;
    private final AdminInterceptor adminInterceptor;
    private final ApprovedInterceptor approvedInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {

        // 로그인 확인
        registry.addInterceptor(myInterceptor)
                .addPathPatterns(
                        "/member/my-page",
                        "/member/password",
                        "/quiz/**",
                        "/admin/**"
                );

        // 관리자 확인
        registry.addInterceptor(adminInterceptor)
                .addPathPatterns("/admin/**");

        // 승인 회원 확인
        registry.addInterceptor(approvedInterceptor)
                .addPathPatterns("/quiz/**");
    }
}
