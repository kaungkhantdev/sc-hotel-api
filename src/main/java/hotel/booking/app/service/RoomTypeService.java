package hotel.booking.app.service;

import hotel.booking.app.dto.request.RoomTypeRequest;
import hotel.booking.app.dto.response.RoomTypeResponse;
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

    public RoomTypeResponse create(RoomTypeRequest request) {
        checkForExistingRoomType(request.getName(), null);

        RoomType roomType = new RoomType();
        roomType.setName(request.getName());
        roomType.setDescription(request.getDescription());
        RoomType saved = roomTypeRepository.save(roomType);
        return new RoomTypeResponse(saved);
    }

    public RoomTypeResponse update(Long id, RoomTypeRequest request) {
        RoomType roomType =  checkRoomTypeById(id);

        if (request.getName() != null && !request.getName().equals(roomType.getName())) {
            checkForExistingRoomType(request.getName(), id);
            roomType.setName(request.getName());
        }

        if (request.getDescription() != null) {
            roomType.setDescription(request.getDescription());
        }

        RoomType updated = roomTypeRepository.save(roomType);
        return new RoomTypeResponse(updated);
    }

    public RoomTypeResponse getById(Long id) {
        return roomTypeRepository.findById(id)
                .map(RoomTypeResponse::new)
                .orElseThrow(() -> new Error("Room type not found with id: " + id));
    }

    public RoomType checkRoomTypeById(Long id) {
        return roomTypeRepository.findById(id)
                .orElseThrow(() -> new Error("Room type not found with id: " + id));
    }

    public void delete(Long id) {
        roomTypeRepository.deleteById(id);
    }

    public Page<RoomTypeResponse> getAll(Pageable pageable) {
        return roomTypeRepository.findAll(pageable).map(RoomTypeResponse::new);
    }
}
