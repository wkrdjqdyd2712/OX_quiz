package com.demo.quiz.dto;

import com.demo.quiz.entity.Quiz;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuizDto {

    private Long id;
    private String content;
    private Boolean answer;
    private String writer;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static QuizDto toDto(Quiz quiz) {
        QuizDto dto = new QuizDto();
        dto.setId(quiz.getId());
        dto.setContent(quiz.getContent());
        dto.setAnswer(quiz.getAnswer());
        dto.setWriter(quiz.getWriter());
        dto.setCreatedAt(quiz.getCreatedAt());
        dto.setUpdatedAt(quiz.getUpdatedAt());
        return dto;
    }

    public static Quiz toEntity(QuizDto dto) {
        Quiz quiz = new Quiz();
        quiz.setId(dto.getId());
        quiz.setContent(dto.getContent());
        quiz.setAnswer(dto.getAnswer());
        quiz.setWriter(dto.getWriter());
        return quiz;
    }
}