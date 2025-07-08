package hotel.booking.app.controller.admin;

import hotel.booking.app.dto.request.RoomRequest;
import hotel.booking.app.dto.response.RoomResponse;
import hotel.booking.app.service.RoomService;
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
@RequestMapping("/api/admin/rooms")
public class AdminRoomController {
    @Autowired
    private RoomService roomService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_READ')")
    public ResponseEntity<ApiResponse<RoomResponse>> create(@Valid @RequestBody RoomRequest request) {
        RoomResponse created = roomService.create(request);
        ApiResponse<RoomResponse> response = ApiResponse.success("Room created successfully", created, null);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_READ')")
    public ResponseEntity<ApiResponse<List<RoomResponse>>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<RoomResponse> hotelPage = roomService.getAll(PageRequest.of(page, size));

        ApiResponse<List<RoomResponse>> response = ApiResponse.success(
                "Rooms retrieved successfully",
                hotelPage.getContent(),
                new ApiPaginationMetadata(hotelPage.getNumber(), hotelPage.getSize(), hotelPage.getTotalPages(), hotelPage.getTotalElements())
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_READ')")
    public ResponseEntity<ApiResponse<RoomResponse>> getById(@PathVariable Long id) {
        RoomResponse room = roomService.getById(id);
        ApiResponse<RoomResponse> response = ApiResponse.success("Room details retrieved successfully", room, null);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_WRITE')")
    public ResponseEntity<ApiResponse<RoomResponse>> update(@PathVariable Long id, @Valid @RequestBody RoomRequest request) {
        RoomResponse updated = roomService.update(id, request);
        ApiResponse<RoomResponse> response = ApiResponse.success("Room updated successfully", updated, null);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_DELETE')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        roomService.delete(id);
        ApiResponse<Void> response = ApiResponse.success("Hotel deleted successfully", null, null);
        return ResponseEntity.ok(response);
    }
}
