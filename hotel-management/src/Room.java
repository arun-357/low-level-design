public class Room {
    private String roomId;
    private boolean isAvailable;
    private RoomType roomType;
    private double pricePerNight;

    public Room(String roomId, RoomType roomType, double pricePerNight) {
        this.roomId = roomId;
        this.isAvailable = true;
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
    }

    public String getRoomId() {
        return roomId;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public RoomType getRoomType() {
        return roomType;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }
}
