package hotel.booking.app.service;

import hotel.booking.app.dto.request.RoomRequest;
import hotel.booking.app.dto.request.RoomUpdateRequest;
import hotel.booking.app.model.Hotel;
import hotel.booking.app.model.Room;
import hotel.booking.app.model.RoomType;
import hotel.booking.app.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RoomService {
    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private RoomTypeService roomTypeService;

    @Autowired
    private HotelService hotelService;

    public Room create(RoomRequest request) {
        Room room = buildRoomFromRequest(request);
        return roomRepository.save(room);
    }

    private Room buildRoomFromRequest(RoomRequest request) {
        Hotel hotel = this.hotelService.checkExitHotel(request.getHotelId());
        RoomType roomType = this.roomTypeService.getById(request.getRoomTypeId());

        Room room = new Room();
        room.setRoomType(roomType);
        room.setHotel(hotel);
        room.setPricePerNight(request.getPricePerNight());
        room.setDescription(request.getDescription());
        room.setCapacity(request.getCapacity());
        room.setAvailability(request.getAvailability());
        room.setCoverImage(request.getCoverImage());
        room.setAdditionalPhotos(request.getAdditionalPhotos());
        return  room;
    }

    public Room update(Long id, RoomUpdateRequest request) {
        Room room = this.getById(id);
        updateRoomFields(room, request);
        return  roomRepository.save(room);
    }

    private void updateRoomFields(Room room, RoomUpdateRequest request) {
        if (request.getHotelId() != null) {
            Hotel hotel = this.hotelService.checkExitHotel(request.getHotelId());
            room.setHotel(hotel);
        }

        if (request.getRoomTypeId() != null) {
            RoomType roomType = this.roomTypeService.getById(request.getRoomTypeId());
            room.setRoomType(roomType);
        }
        if (request.getPricePerNight() != null) room.setPricePerNight(request.getPricePerNight());
        if (request.getCoverImage() != null) room.setCoverImage(request.getCoverImage());
        if (request.getAdditionalPhotos() != null) room.setAdditionalPhotos(request.getAdditionalPhotos());
        if (request.getDescription() != null) room.setDescription(request.getDescription());
        if (request.getCapacity() != null) room.setCapacity(request.getCapacity());
        if (request.getAvailability() != null) room.setAvailability(request.getAvailability());
    }

    public void delete(Long id) {
        roomRepository.deleteById(id);
    }

    public Page<Room> getAll(Pageable pageable) {
        return roomRepository.findAll(pageable);
    }

    public Room getById(Long id) {
        return roomRepository.findById(id)
                .orElseThrow(() -> new Error("Room not found with id: " + id));
    }
}
