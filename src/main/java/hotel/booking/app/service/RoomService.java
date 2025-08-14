package hotel.booking.app.service;

import hotel.booking.app.dto.request.RoomRequest;
import hotel.booking.app.dto.response.RoomResponse;
import hotel.booking.app.model.Hotel;
import hotel.booking.app.model.Room;
import hotel.booking.app.model.RoomType;
import hotel.booking.app.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class RoomService {
    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private RoomTypeService roomTypeService;

    @Autowired
    private HotelService hotelService;

    public RoomResponse create(RoomRequest request) {
        Room room = buildRoomFromRequest(request);
        Room saved = roomRepository.save(room);
        return new RoomResponse(saved);
    }

    private Room buildRoomFromRequest(RoomRequest request) {
        Hotel hotel = this.hotelService.checkExitHotel(request.getHotelId());
        RoomType roomType = this.roomTypeService.checkRoomTypeById(request.getRoomTypeId());

        Room room = new Room();
        room.setRoomType(roomType);
        room.setHotel(hotel);
        room.setPricePerNight(request.getPricePerNight());
        room.setDescription(request.getDescription());
        room.setQuantity(request.getQuantity());
        room.setRoomNumber(request.getRoomNumber());
        room.setAvailability(request.getAvailability());
        return  room;
    }

    public RoomResponse update(Long id, RoomRequest request) {
        Room room = this.checkRoomById(id);
        updateRoomFields(room, request);
        Room saved =  roomRepository.save(room);
        return new RoomResponse(saved);
    }

    private void updateRoomFields(Room room, RoomRequest request) {
        Hotel hotel = this.hotelService.checkExitHotel(request.getHotelId());
        RoomType roomType = this.roomTypeService.checkRoomTypeById(request.getRoomTypeId());

        room.setRoomType(roomType);
        room.setHotel(hotel);
        room.setPricePerNight(request.getPricePerNight());
        room.setDescription(request.getDescription());
        room.setQuantity(request.getQuantity());
        room.setRoomNumber(request.getRoomNumber());
        room.setAvailability(request.getAvailability());
    }

    public void delete(Long id) {
        roomRepository.deleteById(id);
    }

    public Page<RoomResponse> getAll(Pageable pageable) {
        return roomRepository.findAll(pageable).map(RoomResponse::new);
    }

    public Room checkRoomById(Long id) {
        return roomRepository.findById(id)
                .orElseThrow(() -> new Error("Room not found with id: " + id));
    }

    public RoomResponse getById(Long id) {
        return roomRepository.findById(id)
                .map(RoomResponse::new)
                .orElseThrow(() -> new Error("Room not found with id: " + id));
    }
}
