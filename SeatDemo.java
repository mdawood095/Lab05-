// SeatDemo.java
public class SeatDemo {
    public static void main(String[] args) {
        System.out.println("=== SeatDemo ===");
        Seat s1 = new Seat("1-001", Seat.SeatType.REGULAR, Seat.priceForType(Seat.SeatType.REGULAR));
        Seat s2 = new Seat("1-002", Seat.SeatType.PREMIUM, Seat.priceForType(Seat.SeatType.PREMIUM));
        Seat s3 = new Seat("1-003", Seat.SeatType.VIP, Seat.priceForType(Seat.SeatType.VIP));
        Seat s4 = new Seat("1-004", Seat.SeatType.RECLINER, Seat.priceForType(Seat.SeatType.RECLINER));

        System.out.println("Initial seats:");
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);

        System.out.println("\nBooking some seats...");
        System.out.println("Booking 1-001: " + (s1.book() ? "Success" : "Failed"));
        System.out.println("Booking 1-001 again: " + (s1.book() ? "Success" : "Failed (already booked)"));
        System.out.println("Cancelling 1-001: " + (s1.cancelBooking() ? "Success" : "Failed"));
        System.out.println("Cancelling 1-001 again: " + (s1.cancelBooking() ? "Success" : "Failed (wasn't booked)"));

        System.out.println("\nAdjusting price for a seat (premium discount)...");
        System.out.println("Old price for 1-002: " + s2.getPrice());
        s2.setPrice(700.0);
        System.out.println("New price for 1-002: " + s2.getPrice());

        System.out.println("\nFinal seat states:");
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
    }
}
