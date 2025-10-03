// Cinema.java
public class Cinema {
    private String name;
    private Screen[] screens;
    private int screenCount;

    public Cinema(String name, int initialCapacity) {
        this.name = name;
        screens = new Screen[Math.max(1, initialCapacity)];
        screenCount = 0;
    }

    // preload with an array of Screens (used for city preload)
    public Cinema(String name, Screen[] preload) {
        this.name = name;
        this.screens = new Screen[Math.max(1, preload.length)];
        for (int i = 0; i < preload.length; i++) {
            screens[i] = preload[i];
        }
        screenCount = preload.length;
    }

    public String getName() {
        return name;
    }

    public int getScreenCount() {
        return screenCount;
    }

    public void addScreen(Screen s) {
        if (screenCount >= screens.length) {
            // grow by doubling
            Screen[] bigger = new Screen[screens.length * 2 + 1];
            for (int i = 0; i < screens.length; i++) bigger[i] = screens[i];
            screens = bigger;
        }
        screens[screenCount++] = s;
    }

    public Screen findScreenByName(String screenName) {
        for (int i = 0; i < screenCount; i++) {
            if (screens[i].getName().equalsIgnoreCase(screenName)) return screens[i];
        }
        return null;
    }

    public Screen getScreenByIndex(int idx) {
        if (idx < 0 || idx >= screenCount) return null;
        return screens[idx];
    }

    // forward booking/cancel to a particular screen by index or name
    public boolean bookSeat(int screenIndex, String seatId) {
        Screen s = getScreenByIndex(screenIndex);
        if (s == null) return false;
        return s.bookSeatById(seatId);
    }

    public boolean cancelSeat(int screenIndex, String seatId) {
        Screen s = getScreenByIndex(screenIndex);
        if (s == null) return false;
        return s.cancelSeatById(seatId);
    }

    public int totalSeats() {
        int total = 0;
        for (int i = 0; i < screenCount; i++) total += screens[i].totalSeats();
        return total;
    }

    public int availableSeats() {
        int total = 0;
        for (int i = 0; i < screenCount; i++) total += screens[i].availableSeats();
        return total;
    }

    public int countByType(Seat.SeatType type) {
        int cnt = 0;
        for (int i = 0; i < screenCount; i++) cnt += screens[i].countByType(type);
        return cnt;
    }

    public int availableByType(Seat.SeatType type) {
        int cnt = 0;
        for (int i = 0; i < screenCount; i++) cnt += screens[i].availableByType(type);
        return cnt;
    }

    // print reports iterating each screen
    public void printCompactLayouts() {
        System.out.println("Cinema: " + name + " - compact layouts for all screens");
        for (int i = 0; i < screenCount; i++) {
            System.out.printf("  Screen #%d: %s\n", i + 1, screens[i].getName());
            screens[i].printCompactLayout();
        }
    }

    public void printDetailedReports() {
        System.out.println("Cinema: " + name + " - detailed reports for all screens");
        for (int i = 0; i < screenCount; i++) {
            System.out.printf("  Screen #%d: %s\n", i + 1, screens[i].getName());
            screens[i].printDetailedList();
        }
    }

    @Override
    public String toString() {
        return String.format("%s - Screens: %d, Total Seats: %d, Available: %d",
                name, screenCount, totalSeats(), availableSeats());
    }

    // find first available seat by type across screens (returns Seat or null)
    public Seat findFirstAvailableByType(Seat.SeatType type) {
        for (int i = 0; i < screenCount; i++) {
            Seat s = screens[i].findFirstAvailableByType(type);
            if (s != null) return s;
        }
        return null;
    }
}
