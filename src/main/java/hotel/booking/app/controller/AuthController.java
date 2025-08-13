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
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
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

    @PostMapping("/mobile/login")
    public ResponseEntity<ApiResponse<AuthResponse>> loginUserMobile(@RequestBody AuthRequest authRequest) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            authRequest.getEmail(), authRequest.getPassword()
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

    @PostMapping("/mobile/register")
    public ResponseEntity<ApiResponse<AuthResponse>> registerUserMobile(@Valid @RequestBody UserRequest userDTO) {
        try {
            User user = authService.registerUser(userDTO);

            Authentication authentication = new UsernamePasswordAuthenticationToken(user.getEmail(), user.getPassword());
            String token = tokenProvider.generateToken(authentication);

            ApiResponse<AuthResponse> data = new ApiResponse<>(
                    "success",
                    "token",
                    new AuthResponse(token)
            );

            return ResponseEntity.ok(data); // 201 Created
        } catch (RuntimeException e) {
            System.out.println("error msg: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(new ApiResponse<>("error", e.getMessage(), null, null));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<String>> loginUser(@RequestBody AuthRequest authRequest) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            authRequest.getEmail(), authRequest.getPassword()
                    )
            );
            String token = tokenProvider.generateToken(authentication);

            // Create HTTP-only cookie
            ResponseCookie cookie = ResponseCookie.from("access_token", token)
                    .httpOnly(true)           // Makes it HTTP-only (not accessible via JavaScript)
                    .secure(true)             // Only sent over HTTPS (set false for development)
                    .path("/")                // Cookie available for entire domain
                    .maxAge(7 * 24 * 60 * 60) // 7 days in seconds
                    .sameSite("Strict")       // CSRF protection
                    .build();

            ApiResponse<String> data = new ApiResponse<>(
                    "success",
                    "Login successful",
                    "User authenticated successfully"
            );
            // IMPORTANT: Actually add the cookie to the response
            return ResponseEntity.ok()
                    .header(HttpHeaders.SET_COOKIE, cookie.toString())
                    .body(data);
        } catch (Exception e) {
            System.out.println("error msg: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(new ApiResponse<>("error", "Invalid credentials", null, null));
        }
    }

    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<String>> logoutUser() {
        try {
            // Remove HTTP-only cookie
            ResponseCookie cookie = ResponseCookie.from("access_token", "")
                    .httpOnly(true)           // Makes it HTTP-only (not accessible via JavaScript)
                    .secure(true)             // Only sent over HTTPS (set false for development)
                    .path("/")                // Cookie available for entire domain
                    .maxAge(7 * 24 * 60 * 60) // 7 days in seconds
                    .sameSite("Strict")       // CSRF protection
                    .build();

            ApiResponse<String> data = new ApiResponse<>(
                    "success",
                    "Logout successful",
                    "Logout successfully"
            );
            // IMPORTANT: Actually add the cookie to the response
            return ResponseEntity.ok()
                    .header(HttpHeaders.SET_COOKIE, cookie.toString())
                    .body(data);
        } catch (Exception e) {
            System.out.println("error msg: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(new ApiResponse<>("error", "Invalid credentials", null, null));
        }
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<String>> registerUser(@Valid @RequestBody UserRequest userDTO) {
        try {
            User user = authService.registerUser(userDTO);

            Authentication authentication = new UsernamePasswordAuthenticationToken(user.getEmail(), user.getPassword());
            String token = tokenProvider.generateToken(authentication);

            // Create HTTP-only cookie
            ResponseCookie cookie = ResponseCookie.from("access_token", token)
                    .httpOnly(true)           // Makes it HTTP-only (not accessible via JavaScript)
                    .secure(true)             // Only sent over HTTPS (set false for development)
                    .path("/")                // Cookie available for entire domain
                    .maxAge(7 * 24 * 60 * 60) // 7 days in seconds
                    .sameSite("Strict")       // CSRF protection
                    .build();

            ApiResponse<String> data = new ApiResponse<>(
                    "success",
                    "Login successful",
                    "User authenticated successfully"
            );

            // IMPORTANT: Actually add the cookie to the response
            return ResponseEntity.ok()
                    .header(HttpHeaders.SET_COOKIE, cookie.toString())
                    .body(data);
        } catch (RuntimeException e) {
            System.out.println("error msg: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(new ApiResponse<>("error", e.getMessage(), null, null));
        }
    }
}
