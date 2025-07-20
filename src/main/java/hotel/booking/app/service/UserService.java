package hotel.booking.app.service;

import hotel.booking.app.dto.request.UserRequest;
import hotel.booking.app.dto.response.UserResponse;
import hotel.booking.app.model.Role;
import hotel.booking.app.model.User;
import hotel.booking.app.repository.RoleRepository;
import hotel.booking.app.repository.UserRepository;
import hotel.booking.app.util.Separator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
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

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private Separator separator;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public Page<UserResponse> getAllUsers(Pageable pageable) {
        return userRepository.findAll(pageable).map(UserResponse::new);
    }

    public User getByEmail(String email) {
        User user = userRepository.findByEmail(email);
        if (user == null) {
            throw new Error("User not found with email: " + email);
        }
        return user;
    }

    public User buildUser(UserRequest userDTO) {
        // get username
        Separator.EmailParts parts = separator.separateEmail(userDTO.getEmail());
        String username = parts.getUserName();

        User user = new User();
        user.setUserName(username);
        user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        user.setEmail(userDTO.getEmail());
        user.setFirstName(userDTO.getFullName());
        user.setLastName(userDTO.getFullName());

        // Set default role (e.g., "USER")
        Role role = roleRepository.findByName("USER")
                .orElseThrow(() -> new IllegalArgumentException("Role USER not found"));
        user.getRoles().add(role);
        return user;
    }

    public User createUser(UserRequest userDTO) {

        if(userRepository.existsByEmail(userDTO.getEmail())) {
            throw new RuntimeException("Email is already in use. Please choose another one.");
        }
        User user = buildUser(userDTO);
        userRepository.save(user);

        return getByEmail(user.getEmail());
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
