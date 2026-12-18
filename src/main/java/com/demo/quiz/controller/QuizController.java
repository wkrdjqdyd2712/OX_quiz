package com.demo.quiz.controller;

import com.demo.quiz.dto.MemberDto;
import com.demo.quiz.dto.QuizDto;
import com.demo.quiz.service.MemberService;
import com.demo.quiz.service.QuizService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
@RequestMapping("/quiz")
public class QuizController {

    private final QuizService quizService;
    private final MemberService memberService;

    // 랜덤 퀴즈 1개 출력
    @GetMapping("/play")
    public String play(Model model) {
        QuizDto quiz = quizService.findRandomQuiz();
        model.addAttribute("quiz", quiz);
        return "quiz/play";
    }

    // 정답 체크 및 점수 저장 후 결과 화면으로 이동
    // 5.3 퀴즈 풀기 - 제출 답안 채점 후 결과를 세션에 담아 결과 페이지로 리다이렉트
    @PostMapping("/quiz/check")
    public String check(@RequestParam Long id, @RequestParam String answer, RedirectAttributes redirectAttributes) {
        boolean selectedAnswer = "O".equalsIgnoreCase(answer);
        boolean correct = quizService.check(id, selectedAnswer);
        redirectAttributes.addFlashAttribute("correct", correct);
        return "redirect:/quiz/result";
    }

    // 정답 / 오답 결과 화면
    @GetMapping("/result")
    public String result(Model model) {
        if (!model.containsAttribute("isCorrect")) {
            return "redirect:/quiz/play";
        }
        return "quiz/result";
    }
}