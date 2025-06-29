import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class RoomManager {
    private static RoomManager instance;
    private Map<String, Room> rooms;

    private RoomManager() {
        rooms = new HashMap<>();
    }

    public static RoomManager getInstance() {
        if (instance == null) {
            instance = new RoomManager();
        }
        return instance;
    }

    public void addRoom(String roomId, RoomType type, double pricePerNight) {
        rooms.put(roomId, new Room(roomId, type, pricePerNight));
    }

    public Room getRoom(String roomId) {
        return rooms.get(roomId);
    }

    public Map<String, Room> getRooms() {
        return rooms;
    }

    // Pattern: Encapsulates availability logic
    public List<Room> findAvailableRooms(RoomType type, LocalDateTime checkIn, LocalDateTime checkOut) {
        return rooms.values().stream().filter(r -> r.getRoomType() == type && isRoomAvailable(r.getRoomId(), checkIn, checkOut)).collect(Collectors.toList());
    }

    public boolean isRoomAvailable(String roomId, LocalDateTime checkIn, LocalDateTime checkOut) {
        List<Reservation> reservations = ReservationManager.getInstance().getReservations();
        return !reservations.stream().anyMatch(r ->
                r.getRoomId() == roomId &&
                r.getStatus() != ReservationStatus.CHECKED_OUT &&
                !(checkOut.isBefore(r.getStartTime()) || checkIn.isAfter(r.getEndTime()))
        );
    }
}