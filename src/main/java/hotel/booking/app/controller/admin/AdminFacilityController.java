package hotel.booking.app.controller.admin;

import hotel.booking.app.dto.request.FacilityRequest;
import hotel.booking.app.dto.request.FacilityUpdateRequest;
import hotel.booking.app.model.Facility;
import hotel.booking.app.service.FacilityService;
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
@RequestMapping("/api/admin/facilities")
public class AdminFacilityController {
    @Autowired
    private FacilityService facilityService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_WRITE')")
    public ResponseEntity<ApiResponse<Facility>> createFacility(@Valid @RequestBody FacilityRequest request) {
        Facility createdFacility = facilityService.createFacility(request);
        ApiResponse<Facility> response = ApiResponse.success("Facility created successfully", createdFacility, null);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_WRITE')")
    public ResponseEntity<ApiResponse<Facility>> updateFacility(@PathVariable Long id, @Valid @RequestBody FacilityUpdateRequest request) {
        Facility updatedFacility = facilityService.updateFacility(id, request);
        ApiResponse<Facility> response = ApiResponse.success("Facility updated successfully", updatedFacility, null);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_READ')")
    public ResponseEntity<ApiResponse<Facility>> getFacilityById(@PathVariable Long id) {
        Facility facility = facilityService.getFacilityById(id);
        ApiResponse<Facility> response = ApiResponse.success("Facility details retrieved successfully", facility, null);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_READ')")
    public ResponseEntity<ApiResponse<List<Facility>>> getAllFacility(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Page<Facility> facilityPage = facilityService.getAllFacilities(PageRequest.of(page, size));
        ApiResponse<List<Facility>> response = ApiResponse.success(
                "Facility retrieved successfully",
                facilityPage.getContent(),
                new ApiPaginationMetadata(facilityPage.getNumber(), facilityPage.getSize(), facilityPage.getTotalPages(), facilityPage.getTotalElements())
        );
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_DELETE')")
    public ResponseEntity<ApiResponse<Void>> deleteFacility(@PathVariable Long id) {
        facilityService.deleteFacility(id);
        ApiResponse<Void> response = ApiResponse.success("Facility deleted successfully", null, null);
        return ResponseEntity.ok(response);
    }
}
