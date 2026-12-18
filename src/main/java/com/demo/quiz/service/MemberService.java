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


//    로그인 처리
    public MemberDto login(LoginDto dto) {
        //        1. 로그인 아이디로 존재하는지 확인
        Member member = repository
                .findByLoginId(dto.getLoginId()).orElse(null);
//        2. 있으면 비밀번호 맞는지 확인(둘 다 없으면 null 넣으면 됨.)
        if (member == null) {
            return null;
        }
        boolean match = passwordEncoder.matches(
                dto.getPassword(),
                member.getPassword()
        );
//        비밀번호가 틀리면 null
        if (! match){
            return null;
        }
//        entity -> dto로 바꾸고 return
        return MemberDto.toDto(member);
    }

//    아이디로 회원 조회
    public MemberDto findByLoginId(String loginId) {
        Member member = repository.findByLoginId(loginId).orElse(null);
        if (member == null) return null;
        return MemberDto.toDto(member);
    }

//    수정 처리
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
}
