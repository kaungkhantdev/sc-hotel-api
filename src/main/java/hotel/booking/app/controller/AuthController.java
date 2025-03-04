package hotel.booking.app.controller;

import hotel.booking.app.dto.request.AuthRequest;
import hotel.booking.app.dto.request.UserRequest;
import hotel.booking.app.dto.response.AuthResponse;
import hotel.booking.app.model.User;
import hotel.booking.app.security.JwtTokenProvider;
import hotel.booking.app.service.AuthService;
import hotel.booking.app.util.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenProvider tokenProvider;

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> authenticateUser(@RequestBody AuthRequest authRequest) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            authRequest.getUsername(), authRequest.getPassword()
                    )
            );
            String token = tokenProvider.generateToken(authentication);

            ApiResponse<AuthResponse> data = new ApiResponse<>(
                    "success",
                    "token data",
                    new AuthResponse(token)
            );
            return ResponseEntity.ok(data);
        } catch (Exception e) {
            System.out.println("error msg: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(new ApiResponse<>("error", "Invalid credentials", null, null));
        }
    }

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@Valid @RequestBody UserRequest userDTO) {
        try {
            User user = authService.registerUser(userDTO);
            return new ResponseEntity<>("Created", HttpStatus.CREATED); // 201 Created
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);  // 400 Bad Request for duplicate email
        }
    }
}
