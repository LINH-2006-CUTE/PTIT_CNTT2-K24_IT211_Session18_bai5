package ra.edu.ptit_cntt2_it211_session18_ex5.service;

import ra.edu.ptit_cntt2_it211_session18_ex5.model.entity.User;

public interface UserService {
    User changeUserRole(Long userId, String newRole);

    User getCurrentLoggedInUser();
}
