package realestate;

import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<RealEstate> properties = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("realestate.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("#");

                if (parts[0].equalsIgnoreCase("REALESTATE")) {
                    String city = parts[1];
                    double price = Double.parseDouble(parts[2]);
                    int sqm = Integer.parseInt(parts[3]);
                    double rooms = Double.parseDouble(parts[4]);
                    RealEstate.Genre genre = RealEstate.Genre.valueOf(parts[5].toUpperCase());

                    properties.add(new RealEstate(city, price, sqm, rooms, genre));
                }
                else if (parts[0].equalsIgnoreCase("PANEL")) {
                    String city = parts[1];
                    double price = Double.parseDouble(parts[2]);
                    int sqm = Integer.parseInt(parts[3]);
                    double rooms = Double.parseDouble(parts[4]);
                    RealEstate.Genre genre = RealEstate.Genre.valueOf(parts[5].toUpperCase());
                    int floor = Integer.parseInt(parts[6]);
                    boolean insulated = parts[7].equalsIgnoreCase("yes");

                    properties.add(new Panel(city, price, sqm, rooms, genre, floor, insulated));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Print all properties
        for (RealEstate re : properties) {
            System.out.println(re);
        }
    }
}
