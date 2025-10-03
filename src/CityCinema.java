// CityCinema.java
public class CityCinema {
    private String cityName;
    private Cinema[] cinemas;
    private int cinemaCount;

    public CityCinema(String cityName, int initialCapacity) {
        this.cityName = cityName;
        this.cinemas = new Cinema[Math.max(1, initialCapacity)];
        this.cinemaCount = 0;
    }

    // preload constructor
    public CityCinema(String cityName, Cinema[] preload) {
        this.cityName = cityName;
        this.cinemas = new Cinema[Math.max(1, preload.length)];
        for (int i = 0; i < preload.length; i++) cinemas[i] = preload[i];
        this.cinemaCount = preload.length;
    }

    public String getCityName() {
        return cityName;
    }

    public void addCinema(Cinema c) {
        if (cinemaCount >= cinemas.length) {
            Cinema[] bigger = new Cinema[cinemas.length * 2 + 1];
            for (int i = 0; i < cinemas.length; i++) bigger[i] = cinemas[i];
            cinemas = bigger;
        }
        cinemas[cinemaCount++] = c;
    }

    public boolean removeCinemaByName(String name) {
        int found = -1;
        for (int i = 0; i < cinemaCount; i++) {
            if (cinemas[i].getName().equalsIgnoreCase(name)) {
                found = i;
                break;
            }
        }
        if (found == -1) return false;
        // shift left
        for (int i = found; i < cinemaCount - 1; i++) cinemas[i] = cinemas[i + 1];
        cinemaCount--;
        cinemas[cinemaCount] = null;
        return true;
    }

    public Cinema findCinemaByName(String name) {
        for (int i = 0; i < cinemaCount; i++) {
            if (cinemas[i].getName().equalsIgnoreCase(name)) return cinemas[i];
        }
        return null;
    }

    public Cinema getCinemaByIndex(int idx) {
        if (idx < 0 || idx >= cinemaCount) return null;
        return cinemas[idx];
    }

    // relay booking requests: cinemaIndex (0-based), screenIndex (0-based)
    public boolean bookSeat(int cinemaIndex, int screenIndex, String seatId) {
        Cinema c = getCinemaByIndex(cinemaIndex);
        if (c == null) return false;
        return c.bookSeat(screenIndex, seatId);
    }

    public boolean cancelSeat(int cinemaIndex, int screenIndex, String seatId) {
        Cinema c = getCinemaByIndex(cinemaIndex);
        if (c == null) return false;
        return c.cancelSeat(screenIndex, seatId);
    }

    // city-wide aggregates
    public int totalSeats() {
        int tot = 0;
        for (int i = 0; i < cinemaCount; i++) tot += cinemas[i].totalSeats();
        return tot;
    }

    public int availableSeats() {
        int tot = 0;
        for (int i = 0; i < cinemaCount; i++) tot += cinemas[i].availableSeats();
        return tot;
    }

    // discovery helper: first available VIP in city
    public String findFirstAvailableVIP() {
        for (int ci = 0; ci < cinemaCount; ci++) {
            Cinema c = cinemas[ci];
            for (int si = 0; si < c.getScreenCount(); si++) {
                Seat s = c.getScreenByIndex(si).findFirstAvailableByType(Seat.SeatType.VIP);
                if (s != null) {
                    return String.format("%s > %s > %s (%s, %.2f PKR)",
                            c.getName(), c.getScreenByIndex(si).getName(), s.getId(), s.getType(), s.getPrice());
                }
            }
        }
        return null;
    }

    // print compact layouts for whole city
    public void printCityCompactLayouts() {
        System.out.println("City: " + cityName + " - Compact layouts for all cinemas");
        for (int i = 0; i < cinemaCount; i++) {
            System.out.println("Cinema #" + (i + 1) + ": " + cinemas[i].getName());
            cinemas[i].printCompactLayouts();
        }
    }

    // preload helper to build a small city (used in demos)
    public static CityCinema preloadCity(String cityName, PreloadSpec[] specs) {
        // PreloadSpec holds pairs of Cinema name and their Screen[] arrays
        Cinema[] preCinemas = new Cinema[specs.length];
        for (int i = 0; i < specs.length; i++) {
            preCinemas[i] = new Cinema(specs[i].cinemaName, specs[i].screens);
        }
        return new CityCinema(cityName, preCinemas);
    }

    // small helper class for preload
    public static class PreloadSpec {
        public String cinemaName;
        public Screen[] screens;
        public PreloadSpec(String cinemaName, Screen[] screens) {
            this.cinemaName = cinemaName;
            this.screens = screens;
        }
    }
}
