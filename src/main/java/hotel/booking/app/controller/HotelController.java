package hotel.booking.app.controller;

import hotel.booking.app.util.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/hotels")
public class HotelController {
    @GetMapping
    public ResponseEntity<ApiResponse<String>> getHotel() {
        ApiResponse<String> response = ApiResponse.success("Testing hotels", "get hotel", null);
        return ResponseEntity.ok(response);
    }
}
