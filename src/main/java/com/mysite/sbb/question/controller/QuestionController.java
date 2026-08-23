package com.mysite.sbb.question.controller;

import com.mysite.sbb.CommonUtil;
import com.mysite.sbb.answer.AnswerForm;
import com.mysite.sbb.answer.entity.Answer;
import com.mysite.sbb.answer.service.AnswerService;
import com.mysite.sbb.category.entity.Category;
import com.mysite.sbb.category.service.CategoryService;
import com.mysite.sbb.question.QuestionForm;
import com.mysite.sbb.question.entity.Question;
import com.mysite.sbb.question.service.QuestionService;
import com.mysite.sbb.user.entity.SiteUser;
import com.mysite.sbb.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;
import java.util.HashMap;
import java.util.Map;

@RequestMapping("/question")
@RequiredArgsConstructor
@Controller
public class QuestionController {

    private final QuestionService questionService;
    private final UserService userService;
    private final CommonUtil commonUtil;
    private final AnswerService answerService;
    private final CategoryService categoryService;

    // 기본 /question/list 접근 시 기본 카테고리(qna)로 이동
    @GetMapping("/list")
    public String list() {
        return "redirect:/question/list/qna";
    }

    // 카테고리별 질문 목록 조회
    @GetMapping("/list/{category}")
    public String list(Model model,
                       @PathVariable("category") String categoryName,
                       @RequestParam(value = "page", defaultValue = "0") int page,
                       @RequestParam(value = "kw", defaultValue = "") String kw
    ) {
        Category category = this.categoryService.getCategory(categoryName);
        Page<Question> paging = this.questionService.getList(category, page, kw);
        model.addAttribute("category", category);
        model.addAttribute("paging", paging);
        model.addAttribute("kw", kw);

        return "question_list";
    }

    // 질문 상세 조회
    @GetMapping(value = "/detail/{id}")
    public String detail(
            Model model,
            @PathVariable("id") Integer id,
            AnswerForm answerForm,
            @RequestParam(value = "answerPage", defaultValue = "0") int answerPage
    ) {
        Question question = this.questionService.getQuestion(id);
        this.questionService.increaserViewCount(question);
        model.addAttribute("question", question);

        model.addAttribute("questionContentHtml", commonUtil.markdown(question.getContent()));

        Page<Answer> answerPaging = this.answerService.getList(question, answerPage);
        model.addAttribute("answerPaging", answerPaging);

        Map<Integer, String> answerContentMap = new HashMap<>();
        for (Answer answer : question.getAnswerList()) {
            answerContentMap.put(answer.getId(), commonUtil.markdown(answer.getContent()));
        }
        model.addAttribute("answerContentMap", answerContentMap);

        return "question_detail";
    }

    // 기본 /question/create 접근 시 기본 카테고리(qna) 작성 폼으로 이동
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/create")
    public String questionCreate() {
        return "redirect:/question/create/qna";
    }

    // 카테고리별 질문 등록 폼
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/create/{category}")
    public String questionCreate(
            QuestionForm questionForm,
            @PathVariable("category") String categoryName,
            Model model
    ) {
        Category category = this.categoryService.getCategory(categoryName);
        model.addAttribute("category", category);
        return "question_form";
    }

    // 카테고리별 질문 등록 처리
    @PreAuthorize("isAuthenticated()")
    @PostMapping("/create/{category}")
    public String questionCreate(
            @Valid QuestionForm questionForm,
            BindingResult bindingResult,
            @PathVariable("category") String categoryName,
            Principal principal,
            Model model
    ) {
        Category category = this.categoryService.getCategory(categoryName);
        if (bindingResult.hasErrors()) {
            model.addAttribute("category", category);
            return "question_form";
        }
        SiteUser siteUser = this.userService.getUser(principal.getName());
        this.questionService.create(questionForm.getSubject(), questionForm.getContent(), siteUser, category);
        return String.format("redirect:/question/list/%s", categoryName);
    }

    // 질문 수정 폼
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/modify/{id}")
    public String questionModify(
            QuestionForm questionForm,
            @PathVariable("id") Integer id,
            Principal principal,
            Model model) {

        Question question = this.questionService.getQuestion(id);
        if (!question.getAuthor().getUsername().equals(principal.getName())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "수정 권한이 없습니다");
        }

        questionForm.setSubject(question.getSubject());
        questionForm.setContent(question.getContent());
        model.addAttribute("category", question.getCategory());
        return "question_form";
    }

    // 질문 수정 처리
    @PreAuthorize("isAuthenticated()")
    @PostMapping("/modify/{id}")
    public String questionModify(
            @Valid QuestionForm questionForm,
            BindingResult bindingResult,
            Principal principal,
            @PathVariable("id") Integer id,
            Model model) {

        Question question = this.questionService.getQuestion(id);
        if (bindingResult.hasErrors()) {
            model.addAttribute("category", question.getCategory());
            return "question_form";
        }

        if (!question.getAuthor().getUsername().equals(principal.getName())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "수정 권한이 없습니다");
        }
        this.questionService.modify(question, questionForm.getSubject(), questionForm.getContent());
        return String.format("redirect:/question/detail/%s", id);
    }

    // 질문 삭제
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/delete/{id}")
    public String questionDelete(
            Principal principal,
            @PathVariable("id") Integer id
    ) {
        Question question = this.questionService.getQuestion(id);
        if (!question.getAuthor().getUsername().equals(principal.getName())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "삭제 권한이 없습니다");
        }
        String categoryName = (question.getCategory() != null) ? question.getCategory().getName() : "qna";
        this.questionService.delete(question);
        return String.format("redirect:/question/list/%s", categoryName);
    }

    // 추천
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/vote/{id}")
    public String questionVote(
            Principal principal,
            @PathVariable("id") Integer id
    ) {
        Question question = this.questionService.getQuestion(id);
        SiteUser siteUser = this.userService.getUser(principal.getName());

        this.questionService.vote(question, siteUser);
        return String.format("redirect:/question/detail/%s", id);
    }
}