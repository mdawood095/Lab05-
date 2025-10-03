public class CinemaDemo {
    public static void main(String[] args) {
        System.out.println("Welcome to Pakistan CityCinema Demo!");
        System.out.println("Populating cities with cinemas and screens (arrays only)...\n");

        // Build Karachi preloaded cinemas & screens
        Screen[] karScreens1 = new Screen[] {
            new Screen("Atrium - Screen A"), new Screen("Atrium - Screen B")
        };
        Screen[] karScreens2 = new Screen[] {
            new Screen("Nueplex - Main Hall"), new Screen("Nueplex - VIP Hall")
        };
        CityCinema.PreloadSpec[] karSpecs = new CityCinema.PreloadSpec[] {
            new CityCinema.PreloadSpec("Atrium Saddar", karScreens1),
            new CityCinema.PreloadSpec("Nueplex DHA", karScreens2)
        };
        CityCinema karachi = CityCinema.preloadCity("Karachi", karSpecs);

        // Build Lahore
        Screen[] lhrScreens1 = new Screen[] {
            new Screen("CineStar - Township Main"), new Screen("CineStar - Township VIP")
        };
        Screen[] lhrScreens2 = new Screen[] {
            new Screen("CineStar - Gulberg Main"), new Screen("CineStar - Gulberg Small")
        };
        CityCinema.PreloadSpec[] lhrSpecs = new CityCinema.PreloadSpec[] {
            new CityCinema.PreloadSpec("CineStar Township", lhrScreens1),
            new CityCinema.PreloadSpec("CineStar Gulberg", lhrScreens2)
        };
        CityCinema lahore = CityCinema.preloadCity("Lahore", lhrSpecs);

        // Build Islamabad
        Screen[] islScreens1 = new Screen[] {
            new Screen("Centaurus - Megaplex")
        };
        CityCinema.PreloadSpec[] islSpecs = new CityCinema.PreloadSpec[] {
            new CityCinema.PreloadSpec("Centaurus Megaplex", islScreens1)
        };
        CityCinema islamabad = CityCinema.preloadCity("Islamabad", islSpecs);

        // Print compact layouts for each city
        System.out.println("=== Initial Compact Layouts ===");
        karachi.printCityCompactLayouts();
        lahore.printCityCompactLayouts();
        islamabad.printCityCompactLayouts();

        // Simulate bookings: book seat 3-007 in Karachi at Cinema-1 on Screen-1
        System.out.println("=== Simulate booking seat 3-007 in Karachi (Cinema-1 > Screen-1) ===");
        boolean booked = karachi.bookSeat(0, 0, "3-007"); // cinemaIndex 0, screenIndex 0
        System.out.println("First booking attempt: " + (booked ? "Success" : "Failed"));

        // Attempt to book again
        boolean bookedAgain = karachi.bookSeat(0, 0, "3-007");
        System.out.println("Second booking attempt (should be rejected): " + (bookedAgain ? "Success (unexpected)" : "Failed (expected)"));

        // Cancel booking
        boolean cancelled = karachi.cancelSeat(0, 0, "3-007");
        System.out.println("Cancellation attempt: " + (cancelled ? "Success" : "Failed"));

        // Re-print affected Cinema compact layout to confirm state changes
        System.out.println("\n=== Karachi layouts after actions ===");
        karachi.printCityCompactLayouts();

        // Small search task: first available VIP in Lahore
        System.out.println("=== Searching for first available VIP seat in Lahore ===");
        String foundVIP = lahore.findFirstAvailableVIP();
        if (foundVIP != null) {
            System.out.println("First available VIP in Lahore: " + foundVIP);
        } else {
            System.out.println("No available VIP seats found in Lahore.");
        }

        // Print summary lines
        System.out.println("\n=== City Summaries ===");
        System.out.printf("Karachi: Total Seats=%d, Available=%d\n", karachi.totalSeats(), karachi.availableSeats());
        System.out.printf("Lahore: Total Seats=%d, Available=%d\n", lahore.totalSeats(), lahore.availableSeats());
        System.out.printf("Islamabad: Total Seats=%d, Available=%d\n", islamabad.totalSeats(), islamabad.availableSeats());

        System.out.println("\nDemo complete.");
    }
}
