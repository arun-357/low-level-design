import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReservationManager {
    private static ReservationManager instance;
    private Map<String, Reservation> reservations;

    private ReservationManager() {
        reservations = new HashMap<>();
    }

    public static ReservationManager getInstance() {
        if (instance == null) {
            instance = new ReservationManager();
        }
        return instance;
    }

    public List<Reservation> getReservations() {
        return new ArrayList<>(reservations.values());
    }

    public synchronized Reservation createReservation(String rId, String guestId, String roomId, LocalDateTime checkIn, LocalDateTime checkOut) {
        Guest guest = GuestManager.getInstance().getGuest(guestId);
        Room room = RoomManager.getInstance().getRoom(roomId);
        if (room == null || guest == null) {
            throw new IllegalArgumentException("Invalid guest or room");
        }

        if (!room.isAvailable()) {
            throw new IllegalStateException("Room is not available");
        }

        Reservation reservation = new Reservation(rId, guestId, roomId, checkIn, checkOut, room.getPricePerNight());
        reservations.put(rId, reservation);
        return reservation;
    }

    public void checkIn(String reservationId) {
        Reservation reservation = reservations.get(reservationId);
        if (reservation != null && reservation.getStatus() == ReservationStatus.BOOKED) {
            reservation.setStatus(ReservationStatus.CHECKED_IN);
            RoomManager.getInstance().getRoom(reservation.getRoomId()).setAvailable(false);
        }
    }

    public void checkOut(String reservationId) {
        Reservation reservation = reservations.get(reservationId);
        if (reservation != null && reservation.getStatus() == ReservationStatus.CHECKED_IN) {
            reservation.setStatus(ReservationStatus.CHECKED_OUT);
            RoomManager.getInstance().getRoom(reservation.getRoomId()).setAvailable(true);
        }
    }

    public void addPaymentToReservation(String reservationId, PaymentProcessor payment) {
        Reservation reservation = reservations.get(reservationId);
        if (reservation != null) {
            reservation.addPayment(payment);
        }
    }
}
