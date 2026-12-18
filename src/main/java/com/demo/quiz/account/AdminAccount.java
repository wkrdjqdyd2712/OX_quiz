package com.demo.quiz.account;

import com.demo.quiz.entity.Member;
import com.demo.quiz.entity.MemberStatus;
import com.demo.quiz.entity.RoleType;
import com.demo.quiz.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Component
@RequiredArgsConstructor
public class AdminAccount implements CommandLineRunner {

    private final MemberRepository repository;
    private final BCryptPasswordEncoder encoder;

    @Override
    public void run(String[] args) {

        if (repository.existsByLoginId("root")) {
            return;
        }

        Member admin = new Member();
        admin.setLoginId("root");
        admin.setPassword(encoder.encode("admin"));
        admin.setRole(RoleType.ADMIN);
        admin.setStatus(MemberStatus.APPROVED);
        admin.setAnswerTrue(0);
        admin.setAnswerFalse(0);

        repository.save(admin);
    }
}