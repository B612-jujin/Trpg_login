package kr.ac.kopo.cjj.trpg_login.controller;

import kr.ac.kopo.cjj.trpg_login.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/user")
public class UserController {
    private final UserService userService;

    @PostMapping("/register")
    public String register(@RequestParam String username,
                           @RequestParam String password,
                           @RequestParam String email) {
        userService.register(username, password, email);
        return "회원가입 성공";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password) {
        return userService.login(username, password) ? "로그인 성공" : "로그인 실패";
    }

    @PostMapping("/reset-password")
    public String resetPassword(@RequestParam String email) {
        String tempPassword = userService.resetPassword(email);
        return (tempPassword != null) ? "임시 비밀번호: " + tempPassword : "해당 이메일 없음";
    }
}
