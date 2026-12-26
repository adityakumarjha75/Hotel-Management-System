public class Booking {

    private int bookingId;
    private int customerId;
    private int roomId;
    private String checkIn;
    private String checkOut;

    public Booking(int customerId, int roomId,
                   String checkIn, String checkOut) {

        this.customerId = customerId;
        this.roomId = roomId;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    public int getCustomerId() {
        return customerId;
    }

    public int getRoomId() {
        return roomId;
    }

    public String getCheckIn() {
        return checkIn;
    }

    public String getCheckOut() {
        return checkOut;
    }
}
