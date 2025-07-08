package hotel.booking.app.service;

import hotel.booking.app.dto.request.PolicyRequest;
import hotel.booking.app.dto.response.PolicyResponse;
import hotel.booking.app.model.Hotel;
import hotel.booking.app.model.Policy;
import hotel.booking.app.repository.PolicyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class PolicyService {
    @Autowired
    private PolicyRepository policyRepository;

    @Autowired
    private HotelService hotelService;

    private Policy buildPolicy(PolicyRequest request) {
        // hotel
        Hotel hotel = hotelService.checkExitHotel(request.getHotelId());

        Policy policy = new Policy();
        policy.setPolicyKey(request.getPolicyKey());
        policy.setPolicyValue(request.getPolicyValue());
        policy.setIcon(request.getIcon());
        policy.setHotel(hotel);

        return policy;
    }

    private Policy updateBuildPolicy(Policy policy, PolicyRequest request) {
        // hotel
        Hotel hotel = hotelService.checkExitHotel(request.getHotelId());

        policy.setPolicyKey(request.getPolicyKey());
        policy.setPolicyValue(request.getPolicyValue());
        policy.setIcon(request.getIcon());
        policy.setHotel(hotel);

        return policy;
    }

    public Policy checkExitPolicyById(Long id) {
        return policyRepository.findById(id).orElseThrow(() -> new Error("Policy not found with id: " + id));
    }

    public PolicyResponse create(PolicyRequest request) {
        Policy policy = buildPolicy(request);
        Policy saved = policyRepository.save(policy);

        return  new PolicyResponse(saved);
    }

    public PolicyResponse update(Long id, PolicyRequest request) {
        Policy policy = checkExitPolicyById(id);
        Policy updatedPolicy = updateBuildPolicy(policy, request);

        Policy saved = policyRepository.save(updatedPolicy);
        return new PolicyResponse(saved);
    }

    public PolicyResponse getById(Long id) {
        return policyRepository.findById(id)
                .map(PolicyResponse::new)
                .orElseThrow(() -> new Error("Police not found with id: " + id));
    }

    public Page<PolicyResponse> getAll(Pageable pageable) {
        return policyRepository.findAll(pageable).map(PolicyResponse::new);
    }
}
