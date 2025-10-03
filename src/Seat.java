public class Seat {
    public enum SeatType {
        REGULAR, PREMIUM, VIP, RECLINER
    }

    private final String id;    
    private SeatType type;
    private double price;      
    private boolean available;

    public Seat(String id, SeatType type, double price) {
        this.id = id;
        this.type = type;
        this.price = price;
        this.available = true; 
    }

    public String getId() {
        return id;
    }

    public SeatType getType() {
        return type;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setPrice(double newPrice) {
        if (newPrice >= 0) {
            this.price = newPrice;
        }
    }

    public boolean book() {
        if (!available) {
            return false; 
        }
        available = false;
        return true;
    }

    public boolean cancelBooking() {
        if (available) {
            return false;
        }
        available = true;
        return true;
    }

    public void setType(SeatType newType) {
        this.type = newType;
    }

    @Override
    public String toString() {
        String avail = available ? "Available" : "Booked";
        return String.format("Seat %s (%s) - %.2f PKR - %s", id, type, price, avail);
    }

    public static double priceForType(SeatType type) {
        switch (type) {
            case REGULAR: return 500.0;
            case PREMIUM: return 750.0;
            case VIP:     return 1000.0;
            case RECLINER:return 1200.0;
            default:      return 0.0;
        }
    }
}
