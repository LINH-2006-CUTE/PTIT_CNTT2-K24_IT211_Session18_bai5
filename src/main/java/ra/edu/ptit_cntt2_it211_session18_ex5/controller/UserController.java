package ra.edu.ptit_cntt2_it211_session18_ex5.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.dto.response.ApiDataResponse;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.entity.User;
import ra.edu.ptit_cntt2_it211_session18_ex5.service.UserService;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    public ResponseEntity<ApiDataResponse<User>> getMyProfile() {
        User currentUser = userService.getCurrentLoggedInUser();

        currentUser.setPassword("[PROTECTED]");

        ApiDataResponse<User> response = new ApiDataResponse<>(
                true,
                "Lấy thông tin tài khoản hiện tại thành công",
                currentUser,
                HttpStatus.OK
        );
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/role")
    public ResponseEntity<ApiDataResponse<User>> changeRole(
            @PathVariable Long id,
            @RequestParam String role) {

        User updatedUser = userService.changeUserRole(id, role);
        updatedUser.setPassword("[PROTECTED]");

        ApiDataResponse<User> response = new ApiDataResponse<>(
                true,
                "Cập nhật vai trò người dùng thành công",
                updatedUser,
                HttpStatus.OK
        );
        return ResponseEntity.ok(response);
    }
}
