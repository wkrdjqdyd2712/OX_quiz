package com.demo.quiz.service;

import com.demo.quiz.dto.LoginDto;
import com.demo.quiz.dto.MemberDto;
import com.demo.quiz.entity.Member;
import com.demo.quiz.entity.MemberStatus;
import com.demo.quiz.entity.RoleType;
import com.demo.quiz.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MemberService {
    private final MemberRepository repository;
    private final BCryptPasswordEncoder passwordEncoder;

    public boolean signup(MemberDto dto) {
        if (repository.existsByLoginId(dto.getLoginId())) return false;
        Member member = MemberDto.toEntity(dto);

        member.setRole(RoleType.USER);
        member.setStatus(MemberStatus.PENDING);
        member.setAnswerTrue(0);
        member.setAnswerFalse(0);

        member.setPassword(passwordEncoder.encode(dto.getPassword()));
        repository.save(member);

        return true;
    }

    // 로그인 처리
    public MemberDto login(LoginDto dto) {
        Member member = repository
                .findByLoginId(dto.getLoginId()).orElse(null);
        if (member == null) {
            return null;
        }
        boolean match = passwordEncoder.matches(
                dto.getPassword(),
                member.getPassword()
        );
        if (!match) {
            return null;
        }
        return MemberDto.toDto(member);
    }

    // 아이디로 회원 조회
    public MemberDto findByLoginId(String loginId) {
        Member member = repository.findByLoginId(loginId).orElse(null);
        if (member == null) return null;
        return MemberDto.toDto(member);
    }

    // 수정 처리
    public void update(String loginId, String password) {
        Member member = repository.findByLoginId(loginId).orElse(null);
        if (member == null) {
            return;
        }
        member.setPassword(passwordEncoder.encode(password));
        repository.save(member);
    }

    // 전체 회원 조회
    public List<Member> findAll() {
        return repository.findAll();
    }

    // 회원 승인
    public void approve(String loginId) {
        Member member = repository.findByLoginId(loginId).orElse(null);
        if (member == null) {
            return;
        }
        member.setStatus(MemberStatus.APPROVED);
        repository.save(member);
    }

    // [추가] QuizController에서 호출하는 정답/오답 점수 저장 메서드
    public void saveScore(Long memberId, boolean isCorrect) {
        Member member = repository.findById(memberId).orElse(null);
        if (member == null) {
            return;
        }

        int trueCount = member.getAnswerTrue() == null ? 0 : member.getAnswerTrue();
        int falseCount = member.getAnswerFalse() == null ? 0 : member.getAnswerFalse();

        if (isCorrect) {
            member.setAnswerTrue(trueCount + 1);
        } else {
            member.setAnswerFalse(falseCount + 1);
        }
        repository.save(member);
    }
}