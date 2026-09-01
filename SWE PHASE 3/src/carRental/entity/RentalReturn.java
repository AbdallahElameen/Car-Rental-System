package carRental.entity;

import carRental.enums.BookingStatus;
import carRental.enums.VehicleStatus;

public class RentalReturn {
    private int returnID;
    private double milesDriven;
    private String damageReport;
    private boolean maintenanceReq;
    private double finalCost;
    private Booking booking;

    // Creates a rental return record.
    public RentalReturn(int returnID, Booking booking, double milesDriven) {
        this.returnID = returnID;
        this.booking = null;
        this.milesDriven = milesDriven;
        this.damageReport = "";
        this.maintenanceReq = false;
        setBooking(booking);
        this.finalCost = calculateFinalCost();
    }

    // Calculates the final cost including mileage and damage.
    public double calculateFinalCost() {
        double baseCost = booking == null ? 0.0 : booking.calculateCost();
        double mileageCost = milesDriven * 0.25;
        double damageCost = damageReport == null || damageReport.isBlank() ? 0.0 : 150.0;
        this.finalCost = baseCost + mileageCost + damageCost;
        return finalCost;
    }

    // Saves a damage report.
    public void recordDamage(String report) {
        this.damageReport = report;
        this.finalCost = calculateFinalCost();
    }

    // Marks the vehicle for maintenance.
    public void flagForMaintenance() {
        this.maintenanceReq = true;
        if (booking != null && booking.getVehicle() != null) {
            booking.getVehicle().updateStatus(VehicleStatus.UNDER_MAINTENANCE);
        }
    }

    // Closes this rental return record.
    public void closeRecord() {
        if (booking != null) {
            booking.setStatus(BookingStatus.COMPLETED);
        }
    }

    public int getReturnID() {
        return returnID;
    }

    public void setReturnID(int returnID) {
        this.returnID = returnID;
    }

    public double getMilesDriven() {
        return milesDriven;
    }

    public void setMilesDriven(double milesDriven) {
        this.milesDriven = milesDriven;
        this.finalCost = calculateFinalCost();
    }

    public String getDamageReport() {
        return damageReport;
    }

    public void setDamageReport(String damageReport) {
        this.damageReport = damageReport;
        this.finalCost = calculateFinalCost();
    }

    public boolean isMaintenanceReq() {
        return maintenanceReq;
    }

    public void setMaintenanceReq(boolean maintenanceReq) {
        this.maintenanceReq = maintenanceReq;
    }

    public double getFinalCost() {
        return finalCost;
    }

    public void setFinalCost(double finalCost) {
        this.finalCost = finalCost;
    }

    public Booking getBooking() {
        return booking;
    }

    public void setBooking(Booking booking) {
        if (this.booking == booking) {
            return;
        }
        Booking previousBooking = this.booking;
        this.booking = booking;
        if (previousBooking != null && previousBooking.getRentalReturn() == this) {
            previousBooking.setRentalReturn(null);
        }
        if (booking != null && booking.getRentalReturn() != this) {
            booking.setRentalReturn(this);
        }
        this.finalCost = calculateFinalCost();
    }
}
