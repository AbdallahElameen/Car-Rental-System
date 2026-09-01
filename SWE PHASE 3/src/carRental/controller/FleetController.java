package carRental.controller;

import carRental.entity.SeasonalOffer;
import carRental.entity.Vehicle;
import carRental.enums.VehicleStatus;
import java.util.ArrayList;
import java.util.List;



public class FleetController {
    private final List<Vehicle> vehicles;

    // Creates a fleet controller with an empty vehicle list.
    public FleetController() {
        this.vehicles = new ArrayList<>();
    }

    // Adds a vehicle to the fleet.
    public void addVehicle(Vehicle vehicle) {
        if (vehicle != null) {
            vehicles.add(vehicle);
        }
    }

    // Marks a vehicle as decommissioned by id.
    public void decommissionVehicle(int vehicleID) {
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getVehicleID() == vehicleID) {
                vehicle.updateStatus(VehicleStatus.DECOMMISSIONED);
                return;
            }
        }
    }

    // Updates vehicle description and daily rate by id.
    public void updateListing(int vehicleID, String description, double dailyRate) {
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getVehicleID() == vehicleID) {
                vehicle.setDescription(description);
                vehicle.setDailyRate(dailyRate);
                return;
            }
        }
    }

    // Sets a seasonal offer for a vehicle.
    public void setSeasonalRate(int vehicleID, SeasonalOffer offer) {
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getVehicleID() == vehicleID) {
                vehicle.setSeasonalOffer(offer);
                return;
            }
        }
    }

    public List<Vehicle> getVehicles() {
        return vehicles;
    }
}
