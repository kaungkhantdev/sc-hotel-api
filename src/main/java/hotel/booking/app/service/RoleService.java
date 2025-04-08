package hotel.booking.app.service;

import hotel.booking.app.dto.request.RoleRequest;
import hotel.booking.app.dto.request.RoleUpdateRequest;
import hotel.booking.app.dto.response.RoleResponse;
import hotel.booking.app.model.Permission;
import hotel.booking.app.model.Role;
import hotel.booking.app.repository.PermissionRepository;
import hotel.booking.app.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class RoleService {

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PermissionRepository permissionRepository;

    // Check if a role with the given name already exists.
    // If excludeRoleId is provided, skip checking that role.
    public void checkForExistingRoleName(String name, Long excludeRoleId) {
        roleRepository.findByName(name)
                .filter(role -> excludeRoleId == null || role.getId() != excludeRoleId)
                .ifPresent(role -> {
                    throw new RuntimeException("Role with this name already exists.");
                });
    }

    public Role createRole(RoleRequest request) {
        checkForExistingRoleName(request.getName(), null);
        Set<Permission> permissions = getPermissions(request.getPermissionIds());

        Role role = new Role();
        role.setName(request.getName());
        role.setPermissions(permissions);
        return roleRepository.save(role);
    }

    public RoleResponse getRoleById(Long id) {
        return roleRepository.findById(id)
                .map(RoleResponse::new)
                .orElseThrow(() -> new RuntimeException("Role not found with id: " + id));
    }

    public Page<RoleResponse> getAllRoles(Pageable pageable) {
        return roleRepository.findAll(pageable).map(RoleResponse::new);
    }

    public Role updateRole(Long id, RoleUpdateRequest request) {
        Role existingRole = roleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Role not found with id: " + id));

        // Only check for duplicate name if a new name is provided
        if (request.getName() != null) {
            checkForExistingRoleName(request.getName(), id);
            existingRole.setName(request.getName());
        }

        // Only update permissions if provided and not empty
        if (request.getPermissionIds() != null && !request.getPermissionIds().isEmpty()) {
            Set<Permission> permissions = getPermissions(request.getPermissionIds());
            existingRole.setPermissions(permissions);
        }

        return roleRepository.save(existingRole);
    }

    // Helper method to fetch Permission objects from their IDs
    private Set<Permission> getPermissions(Set<Long> permissionIds) {
        return permissionIds.stream()
                .map(permissionRepository::findById)
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(Collectors.toSet());
    }
}
