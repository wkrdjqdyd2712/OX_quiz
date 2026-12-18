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

    private boolean isAdmin(HttpSession session) {
        Object attr = session.getAttribute("loginMember");
        if (!(attr instanceof MemberDto loginMember) || loginMember.getRole() == null) {
            return false;
        }
        return "ADMIN".equals(loginMember.getRole().name());
    }

    @GetMapping("/list")
    public String list(HttpSession session, Model model) {
        MemberDto loginMember = (MemberDto) session.getAttribute("loginMember");
        if (loginMember == null) {
            return "redirect:/member/login";
        }
        if (!isAdmin(session)) {
            return "redirect:/quiz/play";
        }
        model.addAttribute("quizzes", quizService.findAll());
        return "admin/list";
    }

    @PostMapping("/register")
    public String register(@RequestParam("content") String content,
                           @RequestParam("answer") Boolean answer,
                           HttpSession session,
                           RedirectAttributes redirectAttributes) {
        MemberDto loginMember = (MemberDto) session.getAttribute("loginMember");
        if (loginMember == null) {
            return "redirect:/member/login";
        }
        if (!isAdmin(session)) {
            return "redirect:/quiz/play";
        }

        QuizDto dto = new QuizDto();
        dto.setContent(content);
        dto.setAnswer(answer);
        dto.setWriter(loginMember.getLoginId());

        boolean saved = quizService.insertQuiz(dto);
        if (!saved) {
            redirectAttributes.addFlashAttribute("error", "문제 내용과 정답(O/X)을 입력해주세요.");
        }
        return "redirect:/quiz/list";
    }

    @PostMapping("/delete")
    public String delete(@RequestParam("id") Long id,
                         HttpSession session,
                         RedirectAttributes redirectAttributes) {
        MemberDto loginMember = (MemberDto) session.getAttribute("loginMember");
        if (loginMember == null) {
            return "redirect:/member/login";
        }
        if (!isAdmin(session)) {
            return "redirect:/quiz/play";
        }

        quizService.deleteQuiz(id);
        redirectAttributes.addFlashAttribute("message", "퀴즈가 삭제되었습니다.");
        return "redirect:/quiz/list";
    }

    @GetMapping("/play")
    public String play(Model model) {
        QuizDto quiz = quizService.findRandomQuiz();
        model.addAttribute("quiz", quiz);
        return "admin/quiz";
    }

    @PostMapping("/check")
    public String check(@RequestParam("id") Long id,
                        @RequestParam("answer") Boolean userAnswer,
                        HttpSession session,
                        RedirectAttributes redirectAttributes) {
        QuizDto quiz = quizService.findById(id);
        if (quiz == null || quiz.getAnswer() == null || userAnswer == null) {
            return "redirect:/quiz/play";
        }

        boolean isCorrect = quiz.getAnswer().equals(userAnswer);

        MemberDto sessionMember = (MemberDto) session.getAttribute("loginMember");
        if (sessionMember != null && sessionMember.getId() != null) {
            memberService.saveScore(sessionMember.getId(), isCorrect);
            MemberDto updated = memberService.findByLoginId(sessionMember.getLoginId());
            if (updated != null) {
                updated.setPassword(null);
                session.setAttribute("loginMember", updated);
            }
        }

        redirectAttributes.addFlashAttribute("isCorrect", isCorrect);
        redirectAttributes.addFlashAttribute("correctAnswer", quiz.getAnswer());
        redirectAttributes.addFlashAttribute("content", quiz.getContent());

        return "redirect:/quiz/result";
    }

    @GetMapping("/result")
    public String result(Model model) {
        if (!model.containsAttribute("isCorrect")) {
            return "redirect:/quiz/play";
        }
        return "member/result";
    }
}