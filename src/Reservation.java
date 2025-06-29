import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class Reservation {
    private String reservationId;
    private String guestId;
    private String roomId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private ReservationStatus status;
    private long days;
    private double totalAmount;
    private List<PaymentProcessor> payments;

    public Reservation(String reservationId, String guestId, String roomId, LocalDateTime startTime, LocalDateTime endTime, double pricePerNight) {
        this.reservationId = reservationId;
        this.guestId = guestId;
        this.roomId = roomId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = ReservationStatus.BOOKED;
        this.days = startTime.until(endTime, ChronoUnit.DAYS);
        this.totalAmount = days * pricePerNight;
        this.payments = new ArrayList<>();
    }

    public String getReservationId() {
        return reservationId;
    }

    public String getGuestId() {
        return guestId;
    }

    public String getRoomId() {
        return roomId;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ReservationStatus status) {
        this.status = status;
    }

    public long getDays() {
        return days;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public List<PaymentProcessor> getPayments() {
        return payments;
    }

    public void addPayment (PaymentProcessor paymentProcessor) {
        payments.add(paymentProcessor);
    }
}
