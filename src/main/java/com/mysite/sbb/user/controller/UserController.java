package com.mysite.sbb.user.controller;

import com.mysite.sbb.DataNotFoundException;
import com.mysite.sbb.answer.entity.Answer;
import com.mysite.sbb.answer.repository.AnswerRepository;
import com.mysite.sbb.comment.entity.Comment;
import com.mysite.sbb.comment.repository.CommentRepository;
import com.mysite.sbb.question.entity.Question;
import com.mysite.sbb.question.repository.QuestionRepository;
import com.mysite.sbb.user.PasswordModifyForm;
import com.mysite.sbb.user.PasswordResetForm;
import com.mysite.sbb.user.UserCreateForm;
import com.mysite.sbb.user.entity.SiteUser;
import com.mysite.sbb.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.security.Principal;
import java.util.List;

@RequiredArgsConstructor
@Controller
@RequestMapping("/user")
public class UserController {

    private final UserService userService;
    private final QuestionRepository questionRepository;
    private final AnswerRepository answerRepository;
    private final CommentRepository commentRepository;

    @GetMapping("/login")
    public String login() {
        return "login_form";
    }

    @GetMapping("/signup")
    public String signup(UserCreateForm userCreateForm) {
        return "signup_form";
    }

    @PostMapping("/signup")
    public String signup(@Valid UserCreateForm userCreateForm, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "signup_form";
        }
        if (!userCreateForm.getPassword1().equals(userCreateForm.getPassword2())) {
            bindingResult.rejectValue("password2", "passwordInCorrect", "2개의 비밀번호가 일치하지 않습니다.");
            return "signup_form";
        }

        try {
            userService.create(userCreateForm.getUsername(), userCreateForm.getPassword1(), userCreateForm.getEmail());
        } catch (DataIntegrityViolationException e) {
            e.printStackTrace();
            bindingResult.reject("signupFailed", "이미 등록된 사용자입니다.");
            return "signup_form";
        } catch (Exception e) {
            e.printStackTrace();
            bindingResult.reject("signupFailed", e.getMessage());
            return "signup_form";
        }

        return "redirect:/";
    }

    // 본인 프로필 바로가기
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/profile")
    public String profile(Principal principal) {
        return "redirect:/user/profile/" + principal.getName();
    }

    // 특정 사용자 프로필 상세
    @GetMapping("/profile/{username}")
    public String profile(Model model, @PathVariable("username") String username) {
        SiteUser siteUser = this.userService.getUser(username);

        List<Question> questionList = this.questionRepository.findByAuthorOrderByCreateDateDesc(siteUser);
        List<Answer> answerList = this.answerRepository.findByAuthorOrderByCreateDateDesc(siteUser);
        List<Comment> commentList = this.commentRepository.findByAuthorOrderByCreateDateDesc(siteUser);

        model.addAttribute("siteUser", siteUser);
        model.addAttribute("questionList", questionList);
        model.addAttribute("answerList", answerList);
        model.addAttribute("commentList", commentList);

        return "profile";
    }

    // 비밀번호 찾기 (화면 요청)
    @GetMapping("/reset-password")
    public String resetPassword(PasswordResetForm passwordResetForm) {
        return "password_reset_form";
    }

    // 비밀번호 찾기 (임시 비밀번호 생성 및 즉시 노출)
    @PostMapping("/reset-password")
    public String resetPassword(@Valid PasswordResetForm passwordResetForm,
                                BindingResult bindingResult,
                                Model model) {
        if (bindingResult.hasErrors()) {
            return "password_reset_form";
        }

        try {
            String tempPassword = this.userService.resetTempPassword(
                    passwordResetForm.getUsername(),
                    passwordResetForm.getEmail()
            );
            model.addAttribute("tempPassword", tempPassword);
        } catch (DataNotFoundException e) {
            bindingResult.reject("notFound", "사용자명 또는 이메일 정보가 일치하지 않습니다.");
            return "password_reset_form";
        }

        return "password_reset_form";
    }

    // 비밀번호 변경 화면
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/modify-password")
    public String modifyPassword(PasswordModifyForm passwordModifyForm) {
        return "password_modify_form";
    }

    // 비밀번호 변경 처리
    @PreAuthorize("isAuthenticated()")
    @PostMapping("/modify-password")
    public String modifyPassword(@Valid PasswordModifyForm passwordModifyForm,
                                 BindingResult bindingResult,
                                 Principal principal) {
        if (bindingResult.hasErrors()) {
            return "password_modify_form";
        }

        SiteUser user = this.userService.getUser(principal.getName());

        // 현재 비밀번호 일치 확인
        if (!this.userService.isPasswordMatch(user, passwordModifyForm.getCurrentPassword())) {
            bindingResult.rejectValue("currentPassword", "passwordInCorrect", "현재 비밀번호가 일치하지 않습니다.");
            return "password_modify_form";
        }

        // 새 비밀번호 확인 일치 검증
        if (!passwordModifyForm.getNewPassword1().equals(passwordModifyForm.getNewPassword2())) {
            bindingResult.rejectValue("newPassword2", "passwordInCorrect", "새 비밀번호가 일치하지 않습니다.");
            return "password_modify_form";
        }

        this.userService.modifyPassword(user, passwordModifyForm.getNewPassword1());
        return "redirect:/user/profile";
    }
}