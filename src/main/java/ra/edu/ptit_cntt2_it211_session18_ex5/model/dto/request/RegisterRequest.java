package ra.edu.ptit_cntt2_it211_session18_ex5.model.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegisterRequest {
    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không đúng định dạng")
    private String email;

    @NotBlank(message = "Mật khẩu không được để trống")
    private String password;

    private String phone;

    @Pattern(regexp = "ROLE_USER|ROLE_STAFF|ROLE_ADMIN", message = "Role không hợp lệ")
    private String role = "ROLE_USER";
}
