package realestate;

public class Panel extends RealEstate implements PanelInterface {
    private int floor;
    private boolean isInsulated;

    public Panel(String city, double price, int sqm, double numberOfRooms,
                 Genre genre, int floor, boolean isInsulated) {
        super(city, price, sqm, numberOfRooms, genre);
        this.floor = floor;
        this.isInsulated = isInsulated;
    }

    @Override
    public int getTotalPrice() {
        // start from the RealEstate city-modified total
        double total = super.getTotalPrice();

        if (floor >= 0 && floor <= 2) {
            total *= 1.05; // +5%
        } else if (floor == 10) {
            total *= 0.95; // -5%
        }

        if (isInsulated) {
            total *= 1.05; // +5%
        }

        return (int) Math.round(total);
    }

    @Override
    public String toString() {
        return super.toString() + ", Floor: " + floor + ", Insulated: " + isInsulated;
    }

    @Override
    public boolean hasSameAmount(RealEstate other) {
        return this.getTotalPrice() == other.getTotalPrice();
    }

    @Override
    public int roomPrice() {
        if (numberOfRooms <= 0) return 0;
        return (int) Math.round((price * sqm) / numberOfRooms);
    }
}