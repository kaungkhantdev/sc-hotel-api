package hotel.booking.app.controller.admin;

import hotel.booking.app.dto.request.HotelRequest;
import hotel.booking.app.dto.request.HotelUpdateRequest;
import hotel.booking.app.dto.request.RoomRequest;
import hotel.booking.app.dto.request.RoomUpdateRequest;
import hotel.booking.app.model.Hotel;
import hotel.booking.app.model.Room;
import hotel.booking.app.service.HotelService;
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
    public ResponseEntity<ApiResponse<Room>> create(@Valid @RequestBody RoomRequest request) {
        Room created = roomService.create(request);
        ApiResponse<Room> response = ApiResponse.success("Room created successfully", created, null);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_READ')")
    public ResponseEntity<ApiResponse<List<Room>>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<Room> hotelPage = roomService.getAll(PageRequest.of(page, size));

        ApiResponse<List<Room>> response = ApiResponse.success(
                "Rooms retrieved successfully",
                hotelPage.getContent(),
                new ApiPaginationMetadata(hotelPage.getNumber(), hotelPage.getSize(), hotelPage.getTotalPages(), hotelPage.getTotalElements())
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_READ')")
    public ResponseEntity<ApiResponse<Room>> getById(@PathVariable Long id) {
        Room room = roomService.getById(id);
        ApiResponse<Room> response = ApiResponse.success("Room details retrieved successfully", room, null);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_WRITE')")
    public ResponseEntity<ApiResponse<Room>> update(@PathVariable Long id, @Valid @RequestBody RoomUpdateRequest request) {
        Room updated = roomService.update(id, request);
        ApiResponse<Room> response = ApiResponse.success("Room updated successfully", updated, null);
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
