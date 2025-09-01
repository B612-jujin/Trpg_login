package kr.ac.kopo.cjj.trpg_login.service;


import kr.ac.kopo.cjj.trpg_login.domain.User;
import kr.ac.kopo.cjj.trpg_login.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    // 회원가입
    public User register(String username, String password, String email) {
        String hashed = passwordEncoder.encode(password);
        User user = User.builder()
                .username(username)
                .passwordHash(hashed)
                .email(email)
                .build();
        return userRepository.save(user);
    }

    // 로그인
    public boolean login(String username, String password) {
        Optional<User> userOpt = userRepository.findByUsername(username);
        return userOpt.isPresent() &&
                passwordEncoder.matches(password, userOpt.get().getPasswordHash());
    }

    // 비밀번호 찾기 (임시 비밀번호 발급)
    public String resetPassword(String email) {
        Optional<User> userOpt = userRepository.findByEmail(email);
        if (userOpt.isEmpty()) return null;

        String tempPassword = Long.toHexString(Double.doubleToLongBits(Math.random())).substring(0, 8);
        userOpt.get().setPasswordHash(passwordEncoder.encode(tempPassword));
        userRepository.save(userOpt.get());
        return tempPassword; // 메일 전송 로직과 연결 가능
    }
}
