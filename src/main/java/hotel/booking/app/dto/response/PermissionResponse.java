package hotel.booking.app.dto.response;

import hotel.booking.app.model.Permission;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PermissionResponse {
    private long id;
    private String name;

    public PermissionResponse() {}
    public PermissionResponse(Permission permission) {
        this.id = permission.getId();
        this.name = permission.getName();
    }
}
