package hotel.booking.app.controller;

import hotel.booking.app.dto.response.UserResponse;
import hotel.booking.app.service.UserService;
import hotel.booking.app.util.ApiPaginationMetadata;
import hotel.booking.app.util.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*", maxAge = 3600)
public class UserController {

    @Autowired
    private UserService userService;

    // Accessible to any authenticated user
    @GetMapping("/me")
    public ResponseEntity<ApiResponse<UserResponse>> getCurrentUser(Authentication authentication) {
        try {
            // Get username from the authenticated user's token (secure)
            String username = authentication.getName();
            UserResponse user = userService.getUserByUsername(username);

            ApiResponse<UserResponse> data = new ApiResponse<>(
                    "success",
                    "user data",
                    user
            );
            return ResponseEntity.ok(data);
        } catch(Exception error) {
            ApiResponse<UserResponse> errorResponse = new ApiResponse<>(
                    "error",
                    "Something went wrong",
                    null
            );
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
        }
    }

    // Accessible only to ADMIN or SUPER_ADMIN roles
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN')")
    @GetMapping
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Page users = userService.getAllUsers(PageRequest.of(page, size));

        ApiPaginationMetadata paginationMetadata = new ApiPaginationMetadata(
                users.getNumber(),
                users.getSize(),
                users.getTotalPages(),
                users.getTotalElements()
        );

        ApiResponse<List<UserResponse>> data = new ApiResponse<>(
                "success",
                "user data",
                users.getContent(),
                paginationMetadata
        );
        return ResponseEntity.ok(data);
    }
}
