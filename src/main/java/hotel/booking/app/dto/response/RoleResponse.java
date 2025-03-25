package hotel.booking.app.dto.response;

import hotel.booking.app.model.Role;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.stream.Collectors;

@Getter
@Setter
public class RoleResponse {
    private Long id;
    private String name;
    private List<UserResponse> users;
    private List<PermissionResponse> permissions;

    public RoleResponse(Role role) {
        this.id = role.getId();
        this.name = role.getName();
        this.users = role.getUsers().stream()
                .map(UserResponse::new)
                .collect(Collectors.toList());
        this.permissions = role.getPermissions().stream()
                .map(PermissionResponse::new)
                .collect(Collectors.toList());
    }
}
