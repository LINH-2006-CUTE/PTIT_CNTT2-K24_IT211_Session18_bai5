package ra.edu.ptit_cntt2_it211_session18_ex5.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.dto.request.LoginRequest;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.dto.request.RegisterRequest;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.dto.response.ApiDataResponse;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.dto.response.AuthResponse;
import ra.edu.ptit_cntt2_it211_session18_ex5.service.AuthService;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiDataResponse<String>> register(@Valid @RequestBody RegisterRequest request) {
        String result = authService.register(request);
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Đăng ký thành công",
                result,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @PostMapping("/login")
    public ResponseEntity<ApiDataResponse<AuthResponse>> login(@Valid @RequestBody LoginRequest request) {
        AuthResponse response = authService.login(request);
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Đăng nhập thành công",
                response,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

}
