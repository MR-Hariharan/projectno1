import java.util.List;

public class Booking {
    private int bookingId;
    private String userName;
    private int showtimeId;
    private List<String> bookedSeats;
    private double totalPrice;

    public Booking(int bookingId, String userName, int showtimeId, List<String> bookedSeats, double totalPrice) {
        this.bookingId = bookingId;
        this.userName = userName;
        this.showtimeId = showtimeId;
        this.bookedSeats = bookedSeats;
        this.totalPrice = totalPrice;
    }

    @Override
    public String toString() {
        return "--- Booking Confirmation ---\n" +
               "Booking ID: " + bookingId + "\n" +
               "User Name: " + userName + "\n" +
               "Showtime ID: " + showtimeId + "\n" +
               "Seats Booked: " + bookedSeats + "\n" +
               "Total Price: $" + String.format("%.2f", totalPrice) + "\n" +
               "----------------------------";
    }
}