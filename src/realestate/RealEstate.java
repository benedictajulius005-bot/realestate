package realestate;

public class RealEstate implements PropertyInterface {
    protected String city;
    protected double price;   // price per sqm
    protected int sqm;
    protected double numberOfRooms;
    protected Genre genre;

    // Enum moved/expanded to include all options in the text file
    public enum Genre {
        FAMILYHOUSE, CONDOMINIUM, FARM, FLAT
    }

    public RealEstate(String city, double price, int sqm, double numberOfRooms, Genre genre) {
        this.city = city;
        this.price = price;
        this.sqm = sqm;
        this.numberOfRooms = numberOfRooms;
        this.genre = genre;
    }

    @Override
    public void makeDiscount(int percent) {
        if (percent < 0) return;
        price = price * (100 - percent) / 100.0;
    }

    @Override
    public int getTotalPrice() {
        double basePrice = price * sqm;
        double modifier = 1.0;

        switch (city.toLowerCase()) {
            case "budapest": modifier += 0.30; break;
            case "debrecen": modifier += 0.20; break;
            case "nyíregyháza": modifier += 0.15; break;
            default: break;
        }
        return (int) Math.round(basePrice * modifier);
    }

    @Override
    public double averageSqmPerRoom() {
        if (numberOfRooms <= 0) return 0.0;
        return (double) sqm / numberOfRooms;
    }

    @Override
    public String toString() {
        return "City: " + city +
                ", Genre: " + genre +
                ", sqm: " + sqm +
                ", Rooms: " + numberOfRooms +
                ", Price per sqm: " + String.format("%.2f", price) +
                ", Total price: " + getTotalPrice() +
                ", Avg sqm/room: " + String.format("%.2f", averageSqmPerRoom());
    }
}
