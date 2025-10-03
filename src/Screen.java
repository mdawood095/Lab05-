public class Screen {
    private String name;
    private Seat[][] seats; // jagged 2D array
    private int rows;

    public Screen(String name) {
        this.name = name;
        int[] defaultRowLengths = {10, 11, 12, 13, 14};
        initWithRowLengths(defaultRowLengths);
    }

    public Screen(String name, int[] rowLengths) {
        this.name = name;
        initWithRowLengths(rowLengths);
    }

    private void initWithRowLengths(int[] rowLengths) {
        this.rows = rowLengths.length;
        seats = new Seat[rows][];
        for (int r = 0; r < rows; r++) {
            seats[r] = new Seat[rowLengths[r]];
        }
        materializeSeats();
    }

    private void materializeSeats() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < seats[r].length; c++) {
                Seat.SeatType type = deriveTypeForRow(r);
                String id = makeSeatId(r, c);
                double price = Seat.priceForType(type);
                seats[r][c] = new Seat(id, type, price);
            }
        }
    }

    private Seat.SeatType deriveTypeForRow(int rowIndex) {
        int last = rows - 1;
        int penultimate = rows - 2;
        int middle = rows / 2; // floor
        if (rowIndex == last) return Seat.SeatType.RECLINER;
        if (rowIndex == penultimate) return Seat.SeatType.VIP;
        if (rowIndex == middle) return Seat.SeatType.PREMIUM;
        return Seat.SeatType.REGULAR;
    }

    private String makeSeatId(int rowIndex, int colIndex) {
        int humanRow = rowIndex + 1;
        int humanCol = colIndex + 1;
        return String.format("%d-%03d", humanRow, humanCol);
    }

    public String getName() {
        return name;
    }

    public Seat findSeatById(String id) {
        for (int r = 0; r < seats.length; r++) {
            for (int c = 0; c < seats[r].length; c++) {
                if (seats[r][c].getId().equals(id)) return seats[r][c];
            }
        }
        return null;
    }
    public Seat findSeatByCoords(int humanRow, int humanCol) {
        int r = humanRow - 1;
        int c = humanCol - 1;
        if (r < 0 || r >= seats.length) return null;
        if (c < 0 || c >= seats[r].length) return null;
        return seats[r][c];
    }

    public boolean bookSeatById(String id) {
        Seat s = findSeatById(id);
        if (s == null) return false;
        return s.book();
    }

    public boolean cancelSeatById(String id) {
        Seat s = findSeatById(id);
        if (s == null) return false;
        return s.cancelBooking();
    }
    public int totalSeats() {
        int total = 0;
        for (Seat[] row : seats) total += row.length;
        return total;
    }

    public int availableSeats() {
        int cnt = 0;
        for (Seat[] row : seats)
            for (Seat s : row)
                if (s.isAvailable()) cnt++;
        return cnt;
    }

    public int countByType(Seat.SeatType type) {
        int cnt = 0;
        for (Seat[] row : seats)
            for (Seat s : row)
                if (s.getType() == type) cnt++;
        return cnt;
    }

    public int availableByType(Seat.SeatType type) {
        int cnt = 0;
        for (Seat[] row : seats)
            for (Seat s : row)
                if (s.getType() == type && s.isAvailable()) cnt++;
        return cnt;
    }

    public Seat[] seatsByType(Seat.SeatType type) {
        int matches = 0;
        for (Seat[] row : seats)
            for (Seat s : row)
                if (s.getType() == type) matches++;

        Seat[] result = new Seat[matches];
        int idx = 0;
        for (Seat[] row : seats)
            for (Seat s : row)
                if (s.getType() == type) result[idx++] = s;
        return result;
    }

    public Seat[] availableSeatsArray() {
        int matches = 0;
        for (Seat[] row : seats)
            for (Seat s : row)
                if (s.isAvailable()) matches++;

        Seat[] result = new Seat[matches];
        int idx = 0;
        for (Seat[] row : seats)
            for (Seat s : row)
                if (s.isAvailable()) result[idx++] = s;
        return result;
    }
    public void printCompactLayout() {
        System.out.println("Screen: " + name + " (compact layout)");
        for (int r = 0; r < seats.length; r++) {
            System.out.printf("Row %d: ", r + 1);
            for (int c = 0; c < seats[r].length; c++) {
                Seat s = seats[r][c];
                char mark = s.isAvailable() ? 'O' : 'X'; // O = available, X = booked
                // show col with marker and type initial (R,P,V,Re)
                String typeShort = shortType(s.getType());
                System.out.printf("[%s %c] ", String.format("%03d", c + 1), mark);
            }
            System.out.println();
        }
        System.out.println();
    }

    private String shortType(Seat.SeatType t) {
        switch (t) {
            case REGULAR: return "R";
            case PREMIUM: return "P";
            case VIP:     return "V";
            case RECLINER:return "Re";
            default:      return "?";
        }
    }

    public void printDetailedList() {
        System.out.println("Screen: " + name + " (detailed listing)");
        for (Seat[] row : seats) {
            for (Seat s : row) {
                System.out.println(s.toString());
            }
        }
        System.out.println();
    }

    public Seat findFirstAvailableByType(Seat.SeatType type) {
        for (Seat[] row : seats)
            for (Seat s : row)
                if (s.getType() == type && s.isAvailable())
                    return s;
        return null;
    }

    public Seat[] allSeatsArray() {
        int total = totalSeats();
        Seat[] flat = new Seat[total];
        int idx = 0;
        for (Seat[] row : seats)
            for (Seat s : row)
                flat[idx++] = s;
        return flat;
    }
}
