import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class Showtime {
    private int id;
    private int movieId;
    private LocalDateTime showTime;
    private int theaterNumber;
    private Map<String, Boolean> seats; 

    public Showtime(int id, int movieId, LocalDateTime showTime, int theaterNumber) {
        this.id = id;
        this.movieId = movieId;
        this.showTime = showTime;
        this.theaterNumber = theaterNumber;
        this.seats = initializeSeats();
    }

    private Map<String, Boolean> initializeSeats() {
        Map<String, Boolean> initialSeats = new HashMap<>();
        char row = 'A';
        for (int i = 0; i < 5; i++) { 
            for (int j = 1; j <= 10; j++) { 
                initialSeats.put(String.valueOf(row) + j, false);
            }
            row++;
        }
        return initialSeats;
    }

    public void displaySeats() {
        System.out.println("\n--- Seating Chart (O = Available, X = Booked) ---");
        char row = 'A';
        for (int i = 0; i < 5; i++) {
            System.out.print(row + "  ");
            for (int j = 1; j <= 10; j++) {
                String seatNumber = String.valueOf(row) + j;
                if (seats.get(seatNumber)) {
                    System.out.print("X  ");
                } else {
                    System.out.print("O  ");
                }
            }
            System.out.println();
            row++;
        }
    }

    public boolean isSeatAvailable(String seatNumber) {
        return seats.containsKey(seatNumber) && !seats.get(seatNumber);
    }

    public void bookSeat(String seatNumber) {
        if (isSeatAvailable(seatNumber)) {
            seats.put(seatNumber, true);
        }
    }
    public int getId() {
        return id;
    }

    public int getMovieId() {
        return movieId;
    }

    public LocalDateTime getShowTime() {
        return showTime;
    }
    
    public int getTheaterNumber() {
        return theaterNumber;
    }

    @Override
    public String toString() {
        return String.format("Showtime ID: %d | Time: %s | Theater: %d", id, showTime.toString(), theaterNumber);
    }
}