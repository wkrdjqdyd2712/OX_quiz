
package com.demo.quiz.dto;

import com.demo.quiz.entity.Member;
import com.demo.quiz.entity.MemberStatus;
import com.demo.quiz.entity.RoleType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MemberDto {

    private Long id;
    private String loginId;
    private String password;
    private RoleType role;
    private MemberStatus status;
    private Integer answerTrue = 0;
    private Integer answerFalse = 0;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static Member toEntity(MemberDto dto) {
        Member member = new Member();

        member.setLoginId(dto.getLoginId());
        member.setPassword(dto.getPassword());

        return member;
    }

    public static MemberDto toDto(Member member) {
        return new MemberDto(
                member.getId(),
                member.getLoginId(),
                member.getPassword(),
                member.getRole(),
                member.getStatus(),
                member.getAnswerTrue(),
                member.getAnswerFalse(),
                member.getCreatedAt(),
                member.getUpdatedAt()
        );
    }
}
