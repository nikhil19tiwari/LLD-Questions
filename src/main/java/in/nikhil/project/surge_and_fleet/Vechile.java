package in.nikhil.project.surge_and_fleet;

public class Vechile {
    private final int id;
    private final String vehicleName;
    private final VechileType vehicleType;
    private final String ownerName;
    private Location location;

    public Vechile(int id, String vehicleName, VechileType vehicleType, String ownerName, Location location) {
        this.id = id;
        this.vehicleName = vehicleName;
        this.vehicleType = vehicleType;
        this.ownerName = ownerName;
        this.location = location;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getVehicleName() {
        return vehicleName;
    }

    public VechileType getVehicleType() {
        return vehicleType;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public Location getLocation() {
        return location;
    }

    // Setter (only for location, since the other fields are final)
    public synchronized void  setLocation(Location location) {
        this.location = location;
    }
}