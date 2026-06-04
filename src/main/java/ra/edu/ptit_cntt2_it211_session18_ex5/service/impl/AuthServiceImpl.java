package ra.edu.ptit_cntt2_it211_session18_ex5.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.dto.request.LoginRequest;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.dto.request.RegisterRequest;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.dto.response.AuthResponse;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.entity.User;
import ra.edu.ptit_cntt2_it211_session18_ex5.repository.UserRepository;
import ra.edu.ptit_cntt2_it211_session18_ex5.security.jwt.JWTProvider;
import ra.edu.ptit_cntt2_it211_session18_ex5.service.AuthService;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JWTProvider jwtProvider;

    @Override
    public String register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email này đã được sử dụng hệ thống!");
        }

        User user = User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .phone(request.getPhone())
                .role(request.getRole())
                .build();

        userRepository.save(user);
        return "Đăng ký tài khoản thành công!";
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        String accessToken = jwtProvider.generateAccessToken(authentication);
        String refreshToken = jwtProvider.generateRefreshToken(authentication);
        return new AuthResponse(accessToken, refreshToken);
    }
}
