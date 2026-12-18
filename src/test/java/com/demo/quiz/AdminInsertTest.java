
package com.demo.quiz;

import com.demo.quiz.entity.Member;
import com.demo.quiz.entity.MemberStatus;
import com.demo.quiz.entity.RoleType;
import com.demo.quiz.repository.MemberRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootTest
public class AdminInsertTest {

    @Autowired
    private MemberRepository repository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Test
    public void insertAdmin() {

        if (repository.existsByLoginId("root")) {
            return;
        }

        Member member = new Member();

        member.setLoginId("root");
        member.setPassword(passwordEncoder.encode("admin"));
        member.setRole(RoleType.ADMIN);
        member.setStatus(MemberStatus.APPROVED);
        member.setAnswerTrue(0);
        member.setAnswerFalse(0);

        repository.save(member);
    }
}
