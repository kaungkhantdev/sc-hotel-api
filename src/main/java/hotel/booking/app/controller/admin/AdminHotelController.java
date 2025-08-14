package hotel.booking.app.controller.admin;

import hotel.booking.app.dto.request.HotelRequest;
import hotel.booking.app.dto.request.HotelUpdateRequest;
import hotel.booking.app.dto.response.HotelResponse;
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
@RequestMapping("/api/admin/hotels")
public class AdminHotelController {

    @Autowired
    private HotelService hotelService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_READ')")
    public ResponseEntity<ApiResponse<HotelResponse>> createHotel(@Valid @RequestBody HotelRequest request) {
        HotelResponse createdHotel = hotelService.create(request);
        ApiResponse<HotelResponse> response = ApiResponse.success("Hotel created successfully", createdHotel, null);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_READ')")
    public ResponseEntity<ApiResponse<List<HotelResponse>>> getAllHotels(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<HotelResponse> hotelPage = hotelService.getAll(PageRequest.of(page, size));

        ApiResponse<List<HotelResponse>> response = ApiResponse.success(
                "Hotels retrieved successfully",
                hotelPage.getContent(),
                new ApiPaginationMetadata(hotelPage.getNumber(), hotelPage.getSize(), hotelPage.getTotalPages(), hotelPage.getTotalElements())
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_READ')")
    public ResponseEntity<ApiResponse<HotelResponse>> getHotelById(@PathVariable Long id) {
        HotelResponse hotel = hotelService.getById(id);
        ApiResponse<HotelResponse> response = ApiResponse.success("Hotel details retrieved successfully", hotel, null);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_WRITE')")
    public ResponseEntity<ApiResponse<HotelResponse>> updateHotel(@PathVariable Long id, @Valid @RequestBody HotelUpdateRequest request) {
        HotelResponse updatedHotel = hotelService.update(id, request);
        ApiResponse<HotelResponse> response = ApiResponse.success("Hotel updated successfully", updatedHotel, null);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_DELETE')")
    public ResponseEntity<ApiResponse<Void>> deleteHotel(@PathVariable Long id) {
        hotelService.delete(id);
        ApiResponse<Void> response = ApiResponse.success("Hotel deleted successfully", null, null);
        return ResponseEntity.ok(response);
    }
}
