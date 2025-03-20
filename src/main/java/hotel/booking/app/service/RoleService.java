package hotel.booking.app.service;

import hotel.booking.app.dto.request.RoleRequest;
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

    public void checkForExistingRoleName(String name) {
        if (roleRepository.findByName(name) != null) {
            throw new Error("Role with this name already exists.");
        }
    }

    public Role createRole(RoleRequest request) {
        checkForExistingRoleName(request.getName());
        Set<Permission> permissions = request.getPermissionIds().stream()
                .map(permissionRepository::findById)
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(Collectors.toSet());

        Role role = new Role();
        role.setName(request.getName());
        role.setPermissions(permissions);
        return  role;
    }

    public RoleResponse getRoleById(Long id) {
        return roleRepository.findById(id)
                .map(RoleResponse::new)
                .orElseThrow(() -> new Error("Role not found with id: " + id));
    }

    public Page<RoleResponse> getAllRoles(Pageable pageable) {
        return roleRepository.findAll(pageable).map(RoleResponse::new);
    }

    public Role updateRole(Long id, RoleRequest request) {

        checkForExistingRoleName(request.getName());
        Set<Permission> permissions = request.getPermissionIds().stream()
                .map(permissionRepository::findById)
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(Collectors.toSet());

        return roleRepository.findById(id)
                .map(role -> {
                    role.setName(request.getName());
                    role.setPermissions(permissions);
                    return roleRepository.save(role);
                }).orElseThrow(() -> new Error("Role not found with id: " + id));

    }
}
