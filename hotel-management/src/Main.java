import payment.PaymentStartegy;
import payment.UPI;

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        HotelController controller = new HotelController();

        controller.registerGuest("g1", "Arun");
        System.out.println("Guests registered successfully.");

        controller.addRoom("r1", RoomType.SINGLE, 100);
        controller.addRoom("r2", RoomType.DELUXE, 200);
        System.out.println("Rooms added successfully.");

        LocalDateTime checkIn = LocalDateTime.now();
        LocalDateTime checkOut = checkIn.plusDays(2);

        Reservation reservation = controller.createReservation("res1", "g1", "r1", checkIn, checkOut);
        System.out.println("Reservation created: " + reservation.getReservationId() + ", Total Amount: $" + reservation.getTotalAmount());

        controller.checkIn("res1");
        System.out.println("Guest checked in for reservation: " + reservation.getReservationId());

        PaymentStartegy UPI = new UPI("arun@upi");
        controller.payment("p1", "res1", new PaymentProcessor("p1", UPI), reservation.getTotalAmount());

        controller.checkOut("res1");
        System.out.println("Guest checked out for reservation: " + reservation.getReservationId());
    }
}