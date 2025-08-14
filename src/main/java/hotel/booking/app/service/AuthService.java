package hotel.booking.app.service;

import hotel.booking.app.dto.request.UserRequest;
import hotel.booking.app.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserService userService;

    public User registerUser(UserRequest userDTO) {
        return userService.createUser(userDTO);
    }
}
