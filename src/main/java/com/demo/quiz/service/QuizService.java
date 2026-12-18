package com.demo.quiz.service;

import com.demo.quiz.dto.QuizDto;
import com.demo.quiz.entity.Quiz;
import com.demo.quiz.repository.QuizRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class QuizService {

    private final QuizRepository quizRepository;

    // 퀴즈 등록
    public boolean insertQuiz(QuizDto dto) {
        if (dto.getContent() == null || dto.getContent().isBlank()) {
            return false;
        }
        if (dto.getWriter() == null || dto.getWriter().isBlank()) {
            return false;
        }
        if (dto.getAnswer() == null) {
            return false;
        }

        Quiz quiz = QuizDto.toEntity(dto);
        quizRepository.save(quiz);
        return true;
    }

    // 퀴즈 전체 목록 조회
    public List<QuizDto> findAll() {
        List<Quiz> quizzes = quizRepository.findAll();
        List<QuizDto> list = new ArrayList<>();

        for (Quiz quiz : quizzes) {
            list.add(QuizDto.toDto(quiz));
        }

        return list;
    }

    // 퀴즈 1개 조회 (수정 화면용)
    public QuizDto findById(Long id) {
        Quiz quiz = quizRepository.findById(id).orElse(null);
        if (quiz == null) {
            return null;
        }
        return QuizDto.toDto(quiz);
    }

    // 퀴즈 수정
    public boolean updateQuiz(QuizDto dto) {
        if (dto.getId() == null) {
            return false;
        }
        if (dto.getContent() == null || dto.getContent().isBlank()) {
            return false;
        }
        if (dto.getWriter() == null || dto.getWriter().isBlank()) {
            return false;
        }
        if (dto.getAnswer() == null) {
            return false;
        }

        Quiz quiz = quizRepository.findById(dto.getId()).orElse(null);
        if (quiz == null) {
            return false;
        }

        quiz.setContent(dto.getContent());
        quiz.setAnswer(dto.getAnswer());
        quiz.setWriter(dto.getWriter());

        quizRepository.save(quiz);
        return true;
    }

    // 퀴즈 삭제
    public void deleteQuiz(Long id) {
        quizRepository.deleteById(id);
    }

    // 랜덤 퀴즈 1개 조회 (퀴즈 풀기용)
    public QuizDto findRandomQuiz() {
        Quiz quiz = quizRepository.findRandomQuiz().orElse(null);
        if (quiz == null) {
            return null;
        }
        return QuizDto.toDto(quiz);
    }

    // 정답 체크
    public boolean check(Long id, boolean selectedAnswer) {
        Quiz quiz = quizRepository.findById(id).orElse(null);
        if (quiz == null) {
            return false;
        }
        return Boolean.TRUE.equals(quiz.getAnswer()) == selectedAnswer;
    }
}