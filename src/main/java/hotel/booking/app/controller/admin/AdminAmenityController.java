package hotel.booking.app.controller.admin;

import hotel.booking.app.dto.request.AmenityRequest;
import hotel.booking.app.dto.response.AmenityResponse;
import hotel.booking.app.model.Amenity;
import hotel.booking.app.service.AmenityService;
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
@RequestMapping("/api/admin/amenities")
public class AdminAmenityController {
    @Autowired
    private AmenityService amenityService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_READ')")
    public ResponseEntity<ApiResponse<List<AmenityResponse>>> getAllAmenity(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Page<AmenityResponse> amenityPage = amenityService.getAll(PageRequest.of(page, size));

        ApiResponse<List<AmenityResponse>> response = ApiResponse.success(
                "Amenity retrieved successfully",
                amenityPage.getContent(),
                new ApiPaginationMetadata(
                        amenityPage.getNumber(),
                        amenityPage.getSize(),
                        amenityPage.getTotalPages(),
                        amenityPage.getTotalElements()
                )
        );
        return ResponseEntity.ok(response);
    }


    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_WRITE')")
    public ResponseEntity<ApiResponse<AmenityResponse>> createAmenity(@Valid @RequestBody AmenityRequest request) {
        AmenityResponse createdAmenity = amenityService.create(request);
        ApiResponse<AmenityResponse> response = ApiResponse.success("Amenity created successfully", createdAmenity, null);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_READ')")
    public ResponseEntity<ApiResponse<AmenityResponse>> getAmenityById(@PathVariable Long id) {
        AmenityResponse amenity = amenityService.getById(id);
        ApiResponse<AmenityResponse> response = ApiResponse.success("Amenity Detail Data", amenity, null);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_WRITE')")
    public ResponseEntity<ApiResponse<AmenityResponse>> updateAmenity(@PathVariable Long id, @Valid @RequestBody AmenityRequest request) {
        AmenityResponse updatedAmenity = amenityService.update(id, request);
        ApiResponse<AmenityResponse> response = ApiResponse.success("Amenity updated successfully", updatedAmenity, null);
        return ResponseEntity.ok(response);
    }
}
