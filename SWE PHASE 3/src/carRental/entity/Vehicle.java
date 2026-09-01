package carRental.entity;

import carRental.enums.VehicleCategory;
import carRental.enums.VehicleStatus;
import carRental.exception.BookingConflictException;
import carRental.exception.VehicleNotAvailableException;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Vehicle {
    private int vehicleID;
    private String make;
    private String model;
    private double dailyRate;
    private String description;

    private VehicleCategory category;
    private VehicleStatus status;
    private SeasonalOffer seasonalOffer;
    private Staff managedBy;
    private Booking currentBooking;
    private List<String> photos;

    // Creates a vehicle record with the basic listing data.

    public Vehicle(int vehicleID, String make, String model, VehicleCategory category) {
        this.vehicleID = vehicleID;
        this.make = make;
        this.model = model;
        this.category = category;
        this.dailyRate = 100.0;
        this.status = VehicleStatus.AVAILABLE;
        this.description = "";
        this.photos = new ArrayList<>();
        this.seasonalOffer = null;
        this.managedBy = null;
        this.currentBooking = null;
    }

    // Checks whether the vehicle can be booked in the date range.
    public boolean checkAvailability(Date startDate, Date endDate) {
        if (status != VehicleStatus.AVAILABLE) {
            throw new VehicleNotAvailableException(
                    "Vehicle " + vehicleID + " is currently " + status + " and cannot be booked.");
        }
        if (currentBooking == null) {
            return true;
        }
        if (currentBooking.checkConflict(startDate, endDate)) {
            throw new BookingConflictException(
                    "Requested dates overlap with an existing booking for vehicle " + vehicleID + ".");
        }
        return true;
    }

    // Updates the current vehicle status.
    public void updateStatus(VehicleStatus status) {
        this.status = status;
    }

    // Calculates rental cost for a date range.
    public double calculateRentalCost(Date startDate, Date endDate) {
        long diffMs = endDate.getTime() - startDate.getTime();
        long dayMs = 24L * 60L * 60L * 1000L;
        long days = Math.max(diffMs / dayMs, 1L);
        double cost = dailyRate * days;
        if (seasonalOffer != null && seasonalOffer.isActive()) {
            return seasonalOffer.applyDiscount(cost);
        }
        return cost;
    }

    public int getVehicleID() {
        return vehicleID;
    }

    public void setVehicleID(int vehicleID) {
        this.vehicleID = vehicleID;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public VehicleCategory getCategory() {
        return category;
    }

    public void setCategory(VehicleCategory category) {
        this.category = category;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public void setDailyRate(double dailyRate) {
        this.dailyRate = dailyRate;
    }

    public VehicleStatus getStatus() {
        return status;
    }

    public void setStatus(VehicleStatus status) {
        this.status = status;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<String> getPhotos() {
        return photos;
    }

    public void setPhotos(List<String> photos) {
        this.photos = photos;
    }

    public SeasonalOffer getSeasonalOffer() {
        return seasonalOffer;
    }

    public void setSeasonalOffer(SeasonalOffer seasonalOffer) {
        if (this.seasonalOffer == seasonalOffer) {
            return;
        }
        SeasonalOffer previousOffer = this.seasonalOffer;
        this.seasonalOffer = seasonalOffer;
        if (previousOffer != null) {
            previousOffer.removeVehicle(this);
        }
        if (seasonalOffer != null && !seasonalOffer.getVehicles().contains(this)) {
            seasonalOffer.addVehicle(this);
        }
    }

    public Staff getManagedBy() {
        return managedBy;
    }

    public void setManagedBy(Staff managedBy) {
        if (this.managedBy == managedBy) {
            return;
        }
        Staff previousManager = this.managedBy;
        this.managedBy = managedBy;
        if (previousManager != null) {
            previousManager.removeManagedVehicle(this);
        }
        if (managedBy != null && !managedBy.getManagedVehicles().contains(this)) {
            managedBy.manageFleet(this);
        }
    }

    public Booking getCurrentBooking() {
        return currentBooking;
    }

    public void setCurrentBooking(Booking currentBooking) {
        this.currentBooking = currentBooking;
    }
}
