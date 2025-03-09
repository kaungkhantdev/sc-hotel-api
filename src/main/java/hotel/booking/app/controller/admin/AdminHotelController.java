package hotel.booking.app.controller.admin;

import hotel.booking.app.dto.request.HotelRequest;
import hotel.booking.app.model.Hotel;
import hotel.booking.app.service.HotelService;
import hotel.booking.app.util.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/hotels")
public class AdminHotelController {
    @Autowired
    private HotelService hotelService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_READ')")
    public ResponseEntity<ApiResponse<Hotel>> createHotel(@Valid @RequestBody HotelRequest request) {
        Hotel createdData = hotelService.createHotel(request);
        ApiResponse<Hotel> data = new ApiResponse<>(
                "success",
                "created",
                createdData
        );
        return ResponseEntity.ok(data);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_READ')")
    public ResponseEntity<Page<Hotel>> getAllHotels(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(hotelService.getAllHotels(page, size));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_READ')")
    public ResponseEntity<String> getHotelById(@PathVariable Long id) {
//        return ResponseEntity.ok(hotelService.getHotelById(id));
        return ResponseEntity.ok("GET One hotel");

    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_WRITE')")
    public ResponseEntity<String> updateHotel(@PathVariable Long id, @Valid @RequestBody HotelRequest request) {
//        return ResponseEntity.ok(hotelService.updateHotel(id, request));
        return ResponseEntity.ok("Updated hotel");

    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_DELETE')")
    public ResponseEntity<String> deleteHotel(@PathVariable Long id) {
//        hotelService.deleteHotel(id);
        return ResponseEntity.ok("Deleted hotel");
    }

}
