package hotel.booking.app.service;

import hotel.booking.app.dto.response.UserResponse;
import hotel.booking.app.model.User;
import hotel.booking.app.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public Page<UserResponse> getAllUsers(Pageable pageable) {
        return userRepository.findAll(pageable).map(UserResponse::new);
    }

//    public List<UserResponse> getAllUsers() {
//        return userRepository.findAll()
//                .stream()
//                .map(UserResponse::new)
//                .collect(Collectors.toList());
//    }

    public UserResponse getUserByUsername(String username) {
        User user = userRepository.findByUserName(username);

        if (user == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "User not found");
        }

        return new UserResponse(user);
    }

    public User findByUsername(String username) {
        User user = userRepository.findByUserName(username);

        if (user == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "User not found");
        }

       return user;
    }
}
