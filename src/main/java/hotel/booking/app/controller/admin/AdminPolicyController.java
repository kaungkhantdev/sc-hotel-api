package hotel.booking.app.controller.admin;

import hotel.booking.app.dto.request.PolicyRequest;
import hotel.booking.app.dto.response.PolicyResponse;
import hotel.booking.app.service.PolicyService;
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
@RequestMapping("/api/admin/policies")
public class AdminPolicyController {
    @Autowired
    private PolicyService policyService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_WRITE')")
    public ResponseEntity<ApiResponse<PolicyResponse>> createPolicy(@Valid @RequestBody PolicyRequest request) {
        PolicyResponse created = policyService.create(request);
        ApiResponse<PolicyResponse> result = ApiResponse.success("Policy created successfully", created, null);
        return ResponseEntity.ok(result);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_WRITE')")
    public ResponseEntity<ApiResponse<PolicyResponse>> updatePolicy(
            @PathVariable Long id, @Valid @RequestBody PolicyRequest request
    ) {
       PolicyResponse updated = policyService.update(id, request);
       ApiResponse<PolicyResponse> result = ApiResponse.success("Policy updated successfully", updated, null);
       return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_READ')")
    public ResponseEntity<ApiResponse<PolicyResponse>> getPolicy( @PathVariable Long id) {
        PolicyResponse policy = policyService.getById(id);
        ApiResponse<PolicyResponse> result = ApiResponse.success("Policy Data", policy, null);
        return ResponseEntity.ok(result);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN') and hasAuthority('PERMISSION_READ')")
    public ResponseEntity<ApiResponse<List<PolicyResponse>>> getAllPolicy(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Page<PolicyResponse> policyPage = policyService.getAll(PageRequest.of(page, size));

        ApiResponse<List<PolicyResponse>> result = ApiResponse.success(
                "",
                policyPage.getContent(),
                new ApiPaginationMetadata(
                        policyPage.getNumber(),
                        policyPage.getSize(),
                        policyPage.getTotalPages(),
                        policyPage.getTotalElements()
                )
        );
        return ResponseEntity.ok(result);
    }

}
