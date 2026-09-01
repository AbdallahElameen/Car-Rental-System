package carRental.entity;

import carRental.enums.BookingStatus;
import carRental.enums.VehicleStatus;
import java.util.Date;

public class Booking {
    private int bookingID;
    private Date pickupDate;
    private Date returnDate;
    private BookingStatus status;
    private double totalCost;

    private Customer customer;
    private Vehicle vehicle;
    private Payment payment;
    private RentalReturn rentalReturn;

    // Creates a booking and connects it to customer and vehicle.
    public Booking(int bookingID, Customer customer, Vehicle vehicle, Date pickupDate, Date returnDate) {
        this.bookingID = bookingID;
        this.customer = null;
        this.vehicle = null;
        this.pickupDate = pickupDate;
        this.returnDate = returnDate;
        this.status = BookingStatus.PENDING;
        this.payment = null;
        this.rentalReturn = null;
        setCustomer(customer);
        setVehicle(vehicle);
        this.totalCost = calculateCost();
    }

    // Confirms the booking.
    public void confirmBooking() {
        this.status = BookingStatus.CONFIRMED;
        if (vehicle != null) {
            vehicle.updateStatus(VehicleStatus.RENTED);
        }
    }

    // Cancels the booking.
    public void cancelBooking() {
        this.status = BookingStatus.CANCELLED;
        if (vehicle != null) {
            vehicle.updateStatus(VehicleStatus.AVAILABLE);
            if (vehicle.getCurrentBooking() == this) {
                vehicle.setCurrentBooking(null);
            }
        }
    }

    // Calculates and returns the booking cost.
    public double calculateCost() {
        if (vehicle == null || pickupDate == null || returnDate == null) {
            return 0.0;
        }
        this.totalCost = vehicle.calculateRentalCost(pickupDate, returnDate);
        return totalCost;
    }

    // Checks if this booking overlaps with another date range.
    public boolean checkConflict(Date requestedPickup, Date requestedReturn) {
        if (pickupDate == null || returnDate == null || requestedPickup == null || requestedReturn == null) {
            return false;
        }
        // If the new dates touch this booking's dates, there is a conflict.
        return !(requestedReturn.before(pickupDate) || requestedPickup.after(returnDate));
    }

    public int getBookingID() {
        return bookingID;
    }

    public void setBookingID(int bookingID) {
        this.bookingID = bookingID;
    }

    public Date getPickupDate() {
        return pickupDate;
    }

    public void setPickupDate(Date pickupDate) {
        this.pickupDate = pickupDate;
        this.totalCost = calculateCost();
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
        this.totalCost = calculateCost();
    }

    public BookingStatus getStatus() {
        return status;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(double totalCost) {
        this.totalCost = totalCost;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        if (this.customer == customer) {
            return;
        }
        Customer previousCustomer = this.customer;
        this.customer = customer;
        if (previousCustomer != null) {
            previousCustomer.removeBooking(this);
        }
        if (customer != null && !customer.getBookings().contains(this)) {
            customer.addBooking(this);
        }
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        if (this.vehicle == vehicle) {
            return;
        }
        Vehicle previousVehicle = this.vehicle;
        this.vehicle = vehicle;
        if (previousVehicle != null && previousVehicle.getCurrentBooking() == this) {
            previousVehicle.setCurrentBooking(null);
        }
        if (vehicle != null) {
            vehicle.setCurrentBooking(this);
        }
        this.totalCost = calculateCost();
    }

    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        if (this.payment == payment) {
            return;
        }
        Payment previousPayment = this.payment;
        this.payment = payment;
        if (previousPayment != null && previousPayment.getBooking() == this) {
            previousPayment.setBooking(null);
        }
        if (payment != null && payment.getBooking() != this) {
            payment.setBooking(this);
        }
    }

    public RentalReturn getRentalReturn() {
        return rentalReturn;
    }

    public void setRentalReturn(RentalReturn rentalReturn) {
        if (this.rentalReturn == rentalReturn) {
            return;
        }
        RentalReturn previousRentalReturn = this.rentalReturn;
        this.rentalReturn = rentalReturn;
        if (previousRentalReturn != null && previousRentalReturn.getBooking() == this) {
            previousRentalReturn.setBooking(null);
        }
        if (rentalReturn != null && rentalReturn.getBooking() != this) {
            rentalReturn.setBooking(this);
        }
    }
}
