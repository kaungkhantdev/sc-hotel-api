package hotel.booking.app.service;

import hotel.booking.app.dto.request.FacilityRequest;
import hotel.booking.app.dto.request.FacilityUpdateRequest;
import hotel.booking.app.model.Facility;
import hotel.booking.app.repository.FacilityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class FacilityService {

    @Autowired
    private FacilityRepository facilityRepository;

    /**
     * Checks if a facility with the given name exists.
     * When updating, exclude the facility with the provided excludeFacilityId.
     */
    private void checkForExistingFacilityName(String name, Long excludeFacilityId) {
        Facility existing = facilityRepository.findByName(name);
        if (existing != null && (excludeFacilityId == null || existing.getId() != excludeFacilityId)) {
            throw new RuntimeException("Facility with this name already exists.");
        }
    }

    public Facility createFacility(FacilityRequest request) {
        // Check for duplicate name when creating a new facility.
        checkForExistingFacilityName(request.getName(), null);

        Facility facility = new Facility();
        facility.setName(request.getName());
        facility.setDescription(request.getDescription());

        return facilityRepository.save(facility);
    }

    public Facility updateFacility(Long id, FacilityUpdateRequest request) {
        Facility facility = facilityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Facility not found with id: " + id));

        // Only update the name if a new name is provided and it's different from the current name.
        if (request.getName() != null && !request.getName().equals(facility.getName())) {
            checkForExistingFacilityName(request.getName(), id);
            facility.setName(request.getName());
        }

        // Only update the description if provided.
        if (request.getDescription() != null) {
            facility.setDescription(request.getDescription());
        }

        return facilityRepository.save(facility);
    }

    public void deleteFacility(Long id) {
        facilityRepository.deleteById(id);
    }

    public Facility getFacilityById(Long id) {
        return facilityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Facility not found with id: " + id));
    }

    public Page<Facility> getAllFacilities(Pageable pageable) {
        return facilityRepository.findAll(pageable);
    }
}
