package ra.edu.ptit_cntt2_it211_session18_ex5.security.principal;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.entity.User;
import ra.edu.ptit_cntt2_it211_session18_ex5.repository.UserRepository;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findUsersByEmail(email).orElseThrow(() -> new UsernameNotFoundException("Không tìm thấy người dùng"));

        return new CustomUserDetails(user);
    }
}
