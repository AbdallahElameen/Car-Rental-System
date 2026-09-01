package carRental.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class SeasonalOffer {
    private int offerID;
    private double discountRate;
    private Date startDate;
    private Date endDate;
    private String description;
    private List<Vehicle> vehicles;

    // Creates a seasonal offer record.
    public SeasonalOffer(int offerID, double discountRate, Date startDate, Date endDate) {
        this.offerID = offerID;
        this.discountRate = discountRate;
        this.startDate = startDate;
        this.endDate = endDate;
        this.description = "";
        this.vehicles = new ArrayList<>();
    }

    // Checks if the offer is currently active.
    public boolean isActive() {
        Date now = new Date();
        if (startDate == null || endDate == null) {
            return false;
        }
        return !now.before(startDate) && !now.after(endDate);
    }

    // Applies the discount rate to an amount.
    public double applyDiscount(double amount) {
        if (discountRate <= 0) {
            return amount;
        }
        return amount - (amount * discountRate);
    }

    public int getOfferID() {
        return offerID;
    }

    public void setOfferID(int offerID) {
        this.offerID = offerID;
    }

    public double getDiscountRate() {
        return discountRate;
    }

    public void setDiscountRate(double discountRate) {
        this.discountRate = discountRate;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    public void setVehicles(List<Vehicle> vehicles) {
        for (Vehicle vehicle : new ArrayList<>(this.vehicles)) {
            removeVehicle(vehicle);
        }
        if (vehicles != null) {
            for (Vehicle vehicle : vehicles) {
                addVehicle(vehicle);
            }
        }
    }

    public void addVehicle(Vehicle vehicle) {
        if (vehicle == null) {
            return;
        }
        if (!vehicles.contains(vehicle)) {
            vehicles.add(vehicle);
        }
        if (vehicle.getSeasonalOffer() != this) {
            vehicle.setSeasonalOffer(this);
        }
    }

    public void removeVehicle(Vehicle vehicle) {
        if (vehicle == null) {
            return;
        }
        if (vehicles.remove(vehicle) && vehicle.getSeasonalOffer() == this) {
            vehicle.setSeasonalOffer(null);
        }
    }
}
