import java.time.LocalDateTime;
import java.time.Month;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicInteger;

public class MovieBookingSystem {
    private static Map<Integer, Movie> movies = new HashMap<>();
    private static Map<Integer, Showtime> showtimes = new HashMap<>();
    private static List<Booking> bookings = new ArrayList<>();
    private static final double TICKET_PRICE = 10.0;
    private static AtomicInteger bookingIdCounter = new AtomicInteger(1000);

    public static void main(String[] args) {
        initializeData();
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.println("\n--- Movie Ticket Booking System ---");
            System.out.println("1. View Movies");
            System.out.println("2. Book a Ticket");
            System.out.println("3. View Bookings");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); 
                switch (choice) {
                    case 1:
                        viewMovies();
                        break;
                    case 2:
                        bookTicket(scanner);
                        break;
                    case 3:
                        viewBookings();
                        break;
                    case 4:
                        System.out.println("Thank you for using our service!");
                        return;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
            }
        }
    }

    private static void initializeData() {
        movies.put(1, new Movie(1, "The Grand Adventure", "Action", 120));
        movies.put(2, new Movie(2, "Laughing Out Loud", "Comedy", 90));
        movies.put(3, new Movie(3, "The Silent Mystery", "Thriller", 110));
        showtimes.put(101, new Showtime(101, 1, LocalDateTime.of(2025, Month.SEPTEMBER, 19, 14, 0), 1));
        showtimes.put(102, new Showtime(102, 1, LocalDateTime.of(2025, Month.SEPTEMBER, 19, 18, 0), 2));
        showtimes.put(103, new Showtime(103, 2, LocalDateTime.of(2025, Month.SEPTEMBER, 19, 16, 30), 1));
        showtimes.put(104, new Showtime(104, 3, LocalDateTime.of(2025, Month.SEPTEMBER, 19, 21, 0), 2));
    }

    private static void viewMovies() {
        System.out.println("\n--- Now Showing ---");
        movies.values().forEach(System.out::println);
    }

    private static void bookTicket(Scanner scanner) {
        System.out.print("Enter the movie ID you want to watch: ");
        int movieId = scanner.nextInt();
        scanner.nextLine();

        if (!movies.containsKey(movieId)) {
            System.out.println("Movie not found.");
            return;
        }

        System.out.println("\n--- Available Showtimes ---");
        showtimes.values().stream()
                 .filter(s -> s.getMovieId() == movieId)
                 .forEach(System.out::println);

        System.out.print("Enter the showtime ID: ");
        int showtimeId = scanner.nextInt();
        scanner.nextLine();

        if (!showtimes.containsKey(showtimeId)) {
            System.out.println("Showtime not found.");
            return;
        }

        Showtime selectedShowtime = showtimes.get(showtimeId);
        selectedShowtime.displaySeats();

        System.out.print("Enter seat numbers separated by a comma (e.g., A1,A2): ");
        String seatsInput = scanner.nextLine();
        String[] seatNumbersArray = seatsInput.replaceAll("\\s+", "").split(",");
        List<String> seatsToBook = new ArrayList<>();
        
        boolean allSeatsAvailable = true;
        for (String seat : seatNumbersArray) {
            if (selectedShowtime.isSeatAvailable(seat)) {
                seatsToBook.add(seat);
            } else {
                System.out.println("Seat " + seat + " is not available or invalid.");
                allSeatsAvailable = false;
                break;
            }
        }

        if (allSeatsAvailable && !seatsToBook.isEmpty()) {
            System.out.print("Enter your name: ");
            String userName = scanner.nextLine();

            for (String seat : seatsToBook) {
                selectedShowtime.bookSeat(seat);
            }

            double total = seatsToBook.size() * TICKET_PRICE;
            Booking newBooking = new Booking(bookingIdCounter.getAndIncrement(), userName, showtimeId, seatsToBook, total);
            bookings.add(newBooking);
            System.out.println("\nBooking successful!");
            System.out.println(newBooking);
        } else {
            System.out.println("Booking failed. Please try again.");
        }
    }

    private static void viewBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings have been made yet.");
        } else {
            System.out.println("\n--- All Bookings ---");
            bookings.forEach(System.out::println);
        }
    }
}