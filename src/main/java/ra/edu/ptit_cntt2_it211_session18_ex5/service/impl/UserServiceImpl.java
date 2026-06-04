package ra.edu.ptit_cntt2_it211_session18_ex5.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.entity.User;
import ra.edu.ptit_cntt2_it211_session18_ex5.repository.UserRepository;
import ra.edu.ptit_cntt2_it211_session18_ex5.security.principal.CustomUserDetails;
import ra.edu.ptit_cntt2_it211_session18_ex5.service.UserService;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    @Transactional
    public User changeUserRole(Long userId, String newRole) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy tài khoản với ID: " + userId));

        String formattedRole = newRole.trim().toUpperCase();
        if (!formattedRole.startsWith("ROLE_")) {
            formattedRole = "ROLE_" + formattedRole;
        }

        if (!formattedRole.equals("ROLE_ADMIN") && !formattedRole.equals("ROLE_STAFF") && !formattedRole.equals("ROLE_USER")) {
            throw new IllegalArgumentException("Vai trò (Role) không hợp lệ trong hệ thống!");
        }

        user.setRole(formattedRole);
        return userRepository.save(user);
    }

    @Override
    public User getCurrentLoggedInUser() {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        if (principal instanceof CustomUserDetails) {
            String username = ((CustomUserDetails) principal).getUsername();
            return userRepository.findUsersByEmail(username)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy thông tin tài khoản đang đăng nhập!"));
        }

        throw new RuntimeException("Người dùng chưa thực hiện xác thực hoặc Token không hợp lệ!");
    }
}
