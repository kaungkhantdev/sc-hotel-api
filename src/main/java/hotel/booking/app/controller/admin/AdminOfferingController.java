package hotel.booking.app.controller.admin;

import hotel.booking.app.dto.request.OfferingRequest;
import hotel.booking.app.dto.response.OfferingResponse;
import hotel.booking.app.service.OfferingService;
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
@RequestMapping("/api/admin/offerings")
public class AdminOfferingController {
    @Autowired
    private OfferingService offeringService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_READ')")
    public ResponseEntity<ApiResponse<List<OfferingResponse>>> getAllAmenity(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Page<OfferingResponse> amenityPage = offeringService.getAll(PageRequest.of(page, size));

        ApiResponse<List<OfferingResponse>> response = ApiResponse.success(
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
    public ResponseEntity<ApiResponse<OfferingResponse>> createAmenity(@Valid @RequestBody OfferingRequest request) {
        OfferingResponse createdAmenity = offeringService.create(request);
        ApiResponse<OfferingResponse> response = ApiResponse.success("Amenity created successfully", createdAmenity, null);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_READ')")
    public ResponseEntity<ApiResponse<OfferingResponse>> getAmenityById(@PathVariable Long id) {
        OfferingResponse amenity = offeringService.getById(id);
        ApiResponse<OfferingResponse> response = ApiResponse.success("Amenity Detail Data", amenity, null);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_WRITE')")
    public ResponseEntity<ApiResponse<OfferingResponse>> updateAmenity(@PathVariable Long id, @Valid @RequestBody OfferingRequest request) {
        OfferingResponse updatedAmenity = offeringService.update(id, request);
        ApiResponse<OfferingResponse> response = ApiResponse.success("Amenity updated successfully", updatedAmenity, null);
        return ResponseEntity.ok(response);
    }
}
