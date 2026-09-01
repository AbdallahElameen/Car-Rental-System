package carRental.entity;

import java.util.ArrayList;
import java.util.List;

public class Staff extends User {
    private int staffID;
    private String role;
    private List<Vehicle> managedVehicles;
    private List<RentalReturn> rentalReturns;

    // Creates a staff record.
    public Staff(int staffID, String role, String name) {
        super(staffID, "staff" + staffID, "", name, "staff" + staffID + "@mail.com");
        this.staffID = staffID;
        this.role = role;
        this.managedVehicles = new ArrayList<>();
        this.rentalReturns = new ArrayList<>();
    }

    // Processes a rental return record.
    public RentalReturn processRentalReturn(int returnID) {
        for (RentalReturn rentalReturn : rentalReturns) {
            if (rentalReturn.getReturnID() == returnID) {
                rentalReturn.calculateFinalCost();
                if (rentalReturn.getDamageReport() != null && !rentalReturn.getDamageReport().isBlank()) {
                    rentalReturn.flagForMaintenance();
                }
                rentalReturn.closeRecord();
                return rentalReturn;
            }
        }
        return null;
    }

    // Manages one vehicle in the fleet.
    public void manageFleet(Vehicle vehicle) {
        if (vehicle == null) {
            return;
        }
        if (!managedVehicles.contains(vehicle)) {
            managedVehicles.add(vehicle);
        }
        if (vehicle.getManagedBy() != this) {
            vehicle.setManagedBy(this);
        }
    }

    public int getStaffID() {
        return staffID;
    }

    public void setStaffID(int staffID) {
        this.staffID = staffID;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public List<Vehicle> getManagedVehicles() {
        return managedVehicles;
    }

    public void setManagedVehicles(List<Vehicle> managedVehicles) {
        for (Vehicle vehicle : new ArrayList<>(this.managedVehicles)) {
            removeManagedVehicle(vehicle);
        }
        if (managedVehicles != null) {
            for (Vehicle vehicle : managedVehicles) {
                manageFleet(vehicle);
            }
        }
    }

    public void removeManagedVehicle(Vehicle vehicle) {
        if (vehicle == null) {
            return;
        }
        if (managedVehicles.remove(vehicle) && vehicle.getManagedBy() == this) {
            vehicle.setManagedBy(null);
        }
    }

    public void assignRentalReturn(RentalReturn rentalReturn) {
        if (rentalReturn != null && !rentalReturns.contains(rentalReturn)) {
            rentalReturns.add(rentalReturn);
        }
    }

    public List<RentalReturn> getRentalReturns() {
        return rentalReturns;
    }
}
