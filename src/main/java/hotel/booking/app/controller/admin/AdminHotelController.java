package hotel.booking.app.controller.admin;

import hotel.booking.app.dto.request.HotelRequest;
import hotel.booking.app.model.Hotel;
import hotel.booking.app.service.HotelService;
import hotel.booking.app.util.ApiPaginationMetadata;
import hotel.booking.app.util.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hotels")
public class AdminHotelController {
    @Autowired
    private HotelService hotelService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_READ')")
    public ResponseEntity<ApiResponse<Hotel>> createHotel(@Valid @RequestBody HotelRequest request) {
        Hotel createdData = hotelService.createHotel(request);
        ApiResponse<Hotel> data = ApiResponse.<Hotel>success("created", createdData, null);

        return ResponseEntity.ok(data);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_READ')")
    public ResponseEntity<ApiResponse<List<Hotel>>> getAllHotels(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        // ✅ Define generic type for Page
        Page<Hotel> hotelPage = hotelService.getAllHotels(PageRequest.of(page, size));

        // ✅ Ensure correct type inference
        ApiResponse<List<Hotel>> data = ApiResponse.<List<Hotel>>success(
                "user data",
                hotelPage.getContent(),  // Returns List<Hotel>
                new ApiPaginationMetadata(
                        hotelPage.getNumber(),
                        hotelPage.getSize(),
                        hotelPage.getTotalPages(),
                        hotelPage.getTotalElements()
                )
        );

        return ResponseEntity.ok(data);
    }


    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_READ')")
    public ResponseEntity<ApiResponse<Hotel>> getHotelById(@PathVariable Long id) {
        Hotel hotel = hotelService.getHotelById(id);
        ApiResponse<Hotel> data = ApiResponse.<Hotel>success("get by id", hotel, null);
        return ResponseEntity.ok(data);

    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_WRITE')")
    public ResponseEntity<ApiResponse<Hotel>> updateHotel(@PathVariable Long id, @Valid @RequestBody HotelRequest request) {
        Hotel hotel = hotelService.updateHotel(id, request);
        ApiResponse<Hotel> data = ApiResponse.<Hotel>success("updated", hotel, null);
        return ResponseEntity.ok(data);

    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_DELETE')")
    public ResponseEntity<ApiResponse<Hotel>> deleteHotel(@PathVariable Long id) {
        hotelService.deleteHotel(id);
        ApiResponse<Hotel> data = ApiResponse.<Hotel>success("deleted", null, null);
        return ResponseEntity.ok(data);

    }

}
