package hotel.booking.app.service;

import hotel.booking.app.dto.request.HotelRequest;
import hotel.booking.app.dto.request.HotelUpdateRequest;
import hotel.booking.app.model.Facility;
import hotel.booking.app.model.Hotel;
import hotel.booking.app.model.HotelFacility;
import hotel.booking.app.repository.FacilityRepository;
import hotel.booking.app.repository.HotelFacilityRepository;
import hotel.booking.app.repository.HotelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HotelService {

    @Autowired
    private HotelRepository hotelRepository;
    @Autowired
    private HotelFacilityRepository hotelFacilityRepository;
    @Autowired
    private FacilityRepository facilityRepository;

    // Extracted method to avoid code duplication
    private void checkForExistingHotelName(String name) {
        if (hotelRepository.findByName(name) != null) {
            throw new Error("Hotel with this name already exists.");
        }
    }

    public Hotel create(HotelRequest request) {
        checkForExistingHotelName(request.getName());

        Hotel hotel = buildHotelFromRequest(request);

        final Hotel savedHotel = hotelRepository.save(hotel);

        if (hasFacilities(request)) {
            saveHotelFacilities(savedHotel, request.getFacilityIds());
        }

        return savedHotel;
    }

    private Hotel buildHotelFromRequest(HotelRequest request) {
        Hotel hotel = new Hotel();
        hotel.setName(request.getName());
        hotel.setEmail(request.getEmail());
        hotel.setDescription(request.getDescription());
        hotel.setAddress(request.getAddress());
        hotel.setCity(request.getCity());
        hotel.setState(request.getState());
        hotel.setCountry(request.getCountry());
        hotel.setContactNumber(request.getContactNumber());
        return hotel;
    }

    private boolean hasFacilities(HotelRequest request) {
        return request.getFacilityIds() != null && !request.getFacilityIds().isEmpty();
    }

    private void saveHotelFacilities(Hotel hotel, List<Long> facilityIds) {
        List<HotelFacility> facilities = facilityIds.stream()
                .map(facilityId -> createHotelFacility(hotel, facilityId))
                .toList();
        hotelFacilityRepository.saveAll(facilities);
    }

    private HotelFacility createHotelFacility(Hotel hotel, Long facilityId) {
        Facility facility = facilityRepository.findById(facilityId)
                .orElseThrow(() -> new RuntimeException("Facility not found with ID: " + facilityId));
        return new HotelFacility(hotel, facility);
    }

    public Hotel update(Long id, HotelUpdateRequest request) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hotel not found with ID: " + id));

        updateHotelFields(hotel, request);

        // Only update facilities if facilityIds are provided
        if (request.getFacilityIds() != null && !request.getFacilityIds().isEmpty()) {
            updateFacilities(hotel, request.getFacilityIds());
        }

        return hotelRepository.save(hotel);
    }

    private void updateHotelFields(Hotel hotel, HotelUpdateRequest request) {
        if (request.getName() != null) hotel.setName(request.getName());
        if (request.getEmail() != null) hotel.setEmail(request.getEmail());
        if (request.getDescription() != null) hotel.setDescription(request.getDescription());
        if (request.getAddress() != null) hotel.setAddress(request.getAddress());
        if (request.getCity() != null) hotel.setCity(request.getCity());
        if (request.getState() != null) hotel.setState(request.getState());
        if (request.getCountry() != null) hotel.setCountry(request.getCountry());
        if (request.getContactNumber() != null) hotel.setContactNumber(request.getContactNumber());
    }

    private void updateFacilities(Hotel hotel, List<Long> facilityIds) {
        List<HotelFacility> facilities = facilityIds.stream()
                .map(facilityId -> {
                    Facility facility = facilityRepository.findById(facilityId)
                            .orElseThrow(() -> new RuntimeException("Facility not found with ID: " + facilityId));
                    return new HotelFacility(hotel, facility);
                })
                .toList();
        hotelFacilityRepository.saveAll(facilities);
    }

    public void delete(Long id) {
        hotelRepository.deleteById(id);
    }

    public Page<Hotel> getAll(Pageable pageable) {
        return hotelRepository.findAll(pageable);
    }

    public Hotel getById(Long id) {
        return hotelRepository.findById(id)
                .orElseThrow(() -> new Error("Hotel not found with id: " + id));
    }
}
