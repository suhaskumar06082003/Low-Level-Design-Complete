import java.util.*;

enum VehicleType { BICYCLE, TWO_WHEELER, FOUR_WHEELER, BUS }

class Vehicle {
    final String plate;
    final VehicleType type;
    Vehicle(String plate, VehicleType type) {
        this.plate = plate;
        this.type = type;
    }
}

class ParkingSpot {
    final int id;
    final VehicleType allowed;
    boolean occupied;

    ParkingSpot(int idd, VehicleType alloweded) {
        id = idd;
        allowed = alloweded;
    }
}

class ParkingLot {
    private final Map<VehicleType, Queue<ParkingSpot>> freeSpots = new HashMap<>();
    private final Map<String, ParkingSpot> parked = new HashMap<>(); // plate -> spot

    ParkingLot(List<ParkingSpot> spots) {
        for (VehicleType t : VehicleType.values()) freeSpots.put(t, new ArrayDeque<>());
        for (ParkingSpot s : spots) freeSpots.get(s.allowed).offer(s);
    }

    boolean park(Vehicle v) {
        Queue<ParkingSpot> q = freeSpots.get(v.type);
        if (q.isEmpty()) return false;

        ParkingSpot spot = q.poll();
        spot.occupied = true;
        parked.put(v.plate, spot);
        return true;
    }

    boolean unpark(String plate) {
        ParkingSpot spot = parked.remove(plate);
        if (spot == null) return false;

        spot.occupied = false;
        freeSpots.get(spot.allowed).offer(spot);
        return true;
    }
}

public class Main {
    public static void main(String[] args) {
        List<ParkingSpot> spots = new ArrayList<>();
        spots.add(new ParkingSpot(1, VehicleType.TWO_WHEELER));
        spots.add(new ParkingSpot(2, VehicleType.FOUR_WHEELER));
        spots.add(new ParkingSpot(3, VehicleType.BICYCLE));

        ParkingLot lot = new ParkingLot(spots);

        Vehicle v1 = new Vehicle("KA01AA1111", VehicleType.TWO_WHEELER);
        System.out.println(lot.park(v1));          // true
        System.out.println(lot.unpark(v1.plate));  // true
    }
}
