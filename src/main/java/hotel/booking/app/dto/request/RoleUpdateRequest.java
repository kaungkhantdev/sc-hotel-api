package hotel.booking.app.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class RoleUpdateRequest {
    private String name;

    private Set<Long> permissionIds;

    @Override
    public String toString() {
        return "RoleRequest{name='" + name + "', permissionIds=" + permissionIds + "}";
    }
}
