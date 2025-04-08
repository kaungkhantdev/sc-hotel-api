package hotel.booking.app.controller.admin;

import hotel.booking.app.dto.request.RoleRequest;
import hotel.booking.app.dto.request.RoleUpdateRequest;
import hotel.booking.app.dto.response.RoleResponse;
import hotel.booking.app.model.Role;
import hotel.booking.app.service.RoleService;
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
@RequestMapping("/api/admin/roles")
public class AdminRoleController {
    @Autowired
    private RoleService roleService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_WRITE')")
    public ResponseEntity<ApiResponse<Role>> createRole(@Valid @RequestBody RoleRequest request) {
        Role createdRole = roleService.createRole(request);
        ApiResponse<Role> response = ApiResponse.success("Role created successfully", createdRole, null);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_WRITE')")
    public ResponseEntity<ApiResponse<Role>> updateRole(@PathVariable Long id, @Valid @RequestBody RoleUpdateRequest request) {
        Role updatedRole = roleService.updateRole(id, request);
        ApiResponse<Role> response = ApiResponse.success("Role updated successfully", updatedRole, null);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_READ')")
    public ResponseEntity<ApiResponse<RoleResponse>> getRoleById(@PathVariable Long id) {
        RoleResponse role = roleService.getRoleById(id);
        ApiResponse<RoleResponse> response = ApiResponse.success("Role details retrieved successfully", role, null);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_READ')")
    public ResponseEntity<ApiResponse<List<RoleResponse>>> getAllRole(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Page<RoleResponse> rolePage = roleService.getAllRoles(PageRequest.of(page, size));
        ApiResponse<List<RoleResponse>> response = ApiResponse.success(
                "Role retrieved successfully",
                rolePage.getContent(),
                new ApiPaginationMetadata(rolePage.getNumber(), rolePage.getSize(), rolePage.getTotalPages(), rolePage.getTotalElements())
        );
        return ResponseEntity.ok(response);
    }

}
