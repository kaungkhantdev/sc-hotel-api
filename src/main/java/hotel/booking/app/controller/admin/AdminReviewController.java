package hotel.booking.app.controller.admin;

import hotel.booking.app.dto.request.ReviewRequest;
import hotel.booking.app.dto.response.ReviewResponse;
import hotel.booking.app.model.User;
import hotel.booking.app.service.ReviewService;
import hotel.booking.app.service.UserService;
import hotel.booking.app.util.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/reviews")
public class AdminReviewController {
    @Autowired
    private ReviewService reviewService;

    @Autowired
    private UserService userService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_WRITE')")
    public ResponseEntity<ApiResponse<ReviewResponse>> createReview(@RequestBody ReviewRequest request,
                                                                    Authentication authentication) {
        String username = authentication.getName();
        User user = userService.findByUsername(username);

        ReviewResponse created = reviewService.create(request, user);
        ApiResponse<ReviewResponse> result = ApiResponse.success("Review created successfully", created, null);
        return ResponseEntity.ok(result);
    }
}
