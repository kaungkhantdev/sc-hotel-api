package hotel.booking.app.service;

import hotel.booking.app.dto.request.RoomTypeRequest;
import hotel.booking.app.dto.request.RoomTypeUpdateRequest;
import hotel.booking.app.model.Facility;
import hotel.booking.app.model.RoomType;
import hotel.booking.app.repository.RoomTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class RoomTypeService {
    @Autowired
    private RoomTypeRepository roomTypeRepository;

    private void checkForExistingRoomType(String name, Long excludeRomeTypeId) {
        RoomType existing = roomTypeRepository.findByName(name);
        if (existing != null && (excludeRomeTypeId == null || existing.getId() != excludeRomeTypeId)) {
            throw new Error("Room type with this name already exists.");
        }
    }

    public RoomType create(RoomTypeRequest request) {
        checkForExistingRoomType(request.getName(), null);

        RoomType roomType = new RoomType();
        roomType.setName(request.getName());
        roomType.setDescription(request.getDescription());
        return roomTypeRepository.save(roomType);
    }

    public RoomType update(Long id, RoomTypeUpdateRequest request) {
        RoomType roomType = this.getById(id);
        if (request.getName() != null && !request.getName().equals(roomType.getName())) {
            checkForExistingRoomType(request.getName(), id);
            roomType.setName(request.getName());
        }

        if (request.getDescription() != null) {
            roomType.setDescription(request.getDescription());
        }

        return roomTypeRepository.save(roomType);
    }

    public RoomType getById(Long id) {
        return roomTypeRepository.findById(id)
                .orElseThrow(() -> new Error("Room type not found with id: " + id));
    }

    public void delete(Long id) {
        roomTypeRepository.deleteById(id);
    }

    public Page<RoomType> getAll(Pageable pageable) {
        return roomTypeRepository.findAll(pageable);
    }
}
