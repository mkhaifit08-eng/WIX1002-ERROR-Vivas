package viva3;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

class BusTrip {
    private final String tripId;
    private final String route;
    private final String busPlate;
    private final int passengers;
    private final double distanceKm;

    public BusTrip(String tripId, String route, String busPlate, int passengers, double distanceKm) {
        this.tripId = tripId;
        this.route = route;
        this.busPlate = busPlate;
        this.passengers = passengers;
        this.distanceKm = distanceKm;
    }

    public String getTripId() {
        return tripId;
    }

    public String getRoute() {
        return route;
    }

    public String getBusPlate() {
        return busPlate;
    }

    public int getPassengers() {
        return passengers;
    }

    public double getDistanceKm() {
        return distanceKm;
    }

    @Override
    public String toString() {
        return String.format("%-4s %-12s %-9s %3d pax %5.1f km",
                tripId, route, busPlate, passengers, distanceKm);
    }
}

class BusDepot {
    private final ArrayList<BusTrip> trips;

    public BusDepot() {
        trips = new ArrayList<>();
    }

    public void loadTrips(String fileName) {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            br.readLine(); // langkau baris header
            String line;
            int loadedTrips = 0;

            while ((line = br.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                String[] data = line.split(",");
                BusTrip trip = new BusTrip(
                        data[0].trim(),
                        data[1].trim(),
                        data[2].trim(),
                        Integer.parseInt(data[3].trim()),
                        Double.parseDouble(data[4].trim())
                );
                trips.add(trip);
                loadedTrips++;
            }
            System.out.printf("%d trips loaded from %s.%n", loadedTrips, fileName);
        } catch (IOException e) {
            System.out.println("Cannot read file: " + fileName);
        }
    }

    public int getTotalPassengers() {
        int totalPassengers = 0;
        for (BusTrip trip : trips) {
            totalPassengers += trip.getPassengers();
        }
        return totalPassengers;
    }

    public BusTrip findBusiestTrip() {
        if (trips.isEmpty()) {
            return null;
        }
        BusTrip busiestTrip = trips.get(0);
        for (BusTrip trip : trips) {
            if (trip.getPassengers() > busiestTrip.getPassengers()) {
                busiestTrip = trip;
            }
        }
        return busiestTrip;
    }

    public int countTripsAbove(int minPassengers) {
        int count = 0;
        for (BusTrip trip : trips) {
            if (trip.getPassengers() > minPassengers) {
                count++;
            }
        }
        return count;
    }

    public void displayRoute(String route) {
        System.out.printf("Trips on route %s:%n", route);
        int count = 0;
        int totalPassengers = 0;

        for (BusTrip trip : trips) {
            if (trip.getRoute().equalsIgnoreCase(route)) {
                System.out.println(trip);
                totalPassengers += trip.getPassengers();
                count++;
            }
        }

        if (count == 0) {
            System.out.println("No trips found.");
        } else {
            double average = (double) totalPassengers / count;
            System.out.printf("Average passengers: %.2f%n", average);
        }
    }

    public void displayAll() {
        for (BusTrip trip : trips) {
            System.out.println(trip);
        }
    }
}

public class BusReportTest {
    public static void main(String[] args) {
        System.out.println("=== Testing a missing file ===");
        BusDepot empty = new BusDepot();
        empty.loadTrips("no_such_file.txt");

        System.out.println("\n=== Rapid KL Daily Trip Report ===");
        BusDepot depot = new BusDepot();
        depot.loadTrips("bus_trips.txt");
        depot.displayAll();

        System.out.println("\nTotal passengers today: " + depot.getTotalPassengers());
        BusTrip busiest = depot.findBusiestTrip();
        if (busiest != null) {
            System.out.println("Busiest trip: " + busiest.getTripId()
                    + " on route " + busiest.getRoute()
                    + " (" + busiest.getPassengers() + " passengers)");
        }
        System.out.println("Trips with more than 40 passengers: " + depot.countTripsAbove(40));

        System.out.println();
        depot.displayRoute("T789");
        depot.displayRoute("gokl-purple");
        depot.displayRoute("300");
    }
}