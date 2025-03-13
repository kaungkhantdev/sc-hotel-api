package hotel.booking.app.service;

import hotel.booking.app.dto.request.FacilityRequest;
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

    private void checkForExistingFacilityName(String name) {
        if (facilityRepository.findByName(name) != null) {
            throw new Error("Facility with this name already exists.");
        }
    }

    public Facility createFacility(FacilityRequest request) {
        checkForExistingFacilityName(request.getName());

        Facility facility = new Facility();
        facility.setName(request.getName());
        facility.setDescription(request.getDescription());

        return facilityRepository.save(facility);
    }

    public Facility updateFacility(Long id, FacilityRequest request) {
        checkForExistingFacilityName(request.getName());
        return facilityRepository.findById(id)
                .map( facility -> {
                    facility.setName(request.getName());
                    facility.setDescription(request.getDescription());
                    return facilityRepository.save(facility);
                }).orElseThrow(() -> new Error("Facility not found with id: " + id));
    }

    public void deleteFacility(Long id) {
        facilityRepository.deleteById(id);
    }

    public Facility getFacilityById(Long id) {
        return facilityRepository.findById(id)
                .orElseThrow(() -> new Error("Facility not found with id: " + id));
    }

    public Page<Facility> getAllFacilities(Pageable pageable) {
        return facilityRepository.findAll(pageable);
    }
}
