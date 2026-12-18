import payment.PaymentStartegy;

import java.time.LocalDateTime;

public class HotelController {
    private GuestManager guestManager;
    private RoomManager roomManager;
    private ReservationManager reservationManager;

    public HotelController() {
        guestManager = GuestManager.getInstance();
        roomManager = RoomManager.getInstance();
        reservationManager = ReservationManager.getInstance();
    }

    // Method to register a guest
    public void registerGuest(String guestId, String name) {
        guestManager.registerGuest(guestId, name);
    }

    // Method to add a room
    public void addRoom(String roomId, RoomType type, double pricePerNight) {
        roomManager.addRoom(roomId, type, pricePerNight);
    }

    // Method to create a reservation
    public Reservation createReservation(String reservationId, String guestId, String roomId, LocalDateTime checkInDate, LocalDateTime checkOutDate) {
        return reservationManager.createReservation(reservationId, guestId, roomId, checkInDate, checkOutDate);
    }

    // Method to check-in a guest
    public void checkIn(String reservationId) {
        reservationManager.checkIn(reservationId);
    }

    // Method to check-out a guest
    public void checkOut(String reservationId) {
        reservationManager.checkOut(reservationId);
    }

    public void payment(String paymentId, String reservationId, PaymentProcessor paymentProcessor, double amount) {
        reservationManager.addPaymentToReservation(reservationId, paymentProcessor);
        paymentProcessor.process(amount);
    }
}
