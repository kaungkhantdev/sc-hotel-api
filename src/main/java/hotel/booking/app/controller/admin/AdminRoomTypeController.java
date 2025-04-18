package hotel.booking.app.controller.admin;

import hotel.booking.app.dto.request.FacilityRequest;
import hotel.booking.app.dto.request.FacilityUpdateRequest;
import hotel.booking.app.dto.request.RoomTypeRequest;
import hotel.booking.app.dto.request.RoomTypeUpdateRequest;
import hotel.booking.app.model.Facility;
import hotel.booking.app.model.RoomType;
import hotel.booking.app.service.FacilityService;
import hotel.booking.app.service.RoomTypeService;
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
@RequestMapping("/api/admin/room-types")
public class AdminRoomTypeController {
    @Autowired
    private RoomTypeService roomTypeService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_WRITE')")
    public ResponseEntity<ApiResponse<RoomType>> createRoomType(@Valid @RequestBody RoomTypeRequest request) {
        RoomType createdRoomType = roomTypeService.create(request);
        ApiResponse<RoomType> response = ApiResponse.success("Room type created successfully", createdRoomType, null);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_WRITE')")
    public ResponseEntity<ApiResponse<RoomType>> updateRoomType(@PathVariable Long id, @Valid @RequestBody RoomTypeUpdateRequest request) {
        RoomType updatedRoomType = roomTypeService.update(id, request);
        ApiResponse<RoomType> response = ApiResponse.success("Room type updated successfully", updatedRoomType, null);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_READ')")
    public ResponseEntity<ApiResponse<RoomType>> getRoomTypeById(@PathVariable Long id) {
        RoomType roomType = roomTypeService.getById(id);
        ApiResponse<RoomType> response = ApiResponse.success("Room type details retrieved successfully", roomType, null);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_READ')")
    public ResponseEntity<ApiResponse<List<RoomType>>> getAllRoomType(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Page<RoomType> roomTypePage = roomTypeService.getAll(PageRequest.of(page, size));
        ApiResponse<List<RoomType>> response = ApiResponse.success(
                "Room type retrieved successfully",
                roomTypePage.getContent(),
                new ApiPaginationMetadata(roomTypePage.getNumber(), roomTypePage.getSize(), roomTypePage.getTotalPages(), roomTypePage.getTotalElements())
        );
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_DELETE')")
    public ResponseEntity<ApiResponse<Void>> deleteRoomType(@PathVariable Long id) {
        roomTypeService.delete(id);
        ApiResponse<Void> response = ApiResponse.success("Room type deleted successfully", null, null);
        return ResponseEntity.ok(response);
    }
}
