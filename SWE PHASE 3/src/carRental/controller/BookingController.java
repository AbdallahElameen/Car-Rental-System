package carRental.controller;

import carRental.entity.Booking;
import carRental.entity.Customer;
import carRental.entity.Vehicle;
import carRental.exception.BookingConflictException;
import carRental.exception.BookingNotFoundException;
import carRental.exception.CustomerNotFoundException;
import carRental.exception.InvalidDateRangeException;
import carRental.exception.VehicleNotAvailableException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class BookingController {
    private final List<Vehicle> vehicles;
    private final List<Booking> bookings;

    // Creates a booking controller with empty lists.
    public BookingController() {
        this.vehicles = new ArrayList<>();
        this.bookings = new ArrayList<>();
    }

    // Creates a booking controller with existing vehicle and booking lists.
    public BookingController(List<Vehicle> vehicles, List<Booking> bookings) {
        this.vehicles = vehicles;
        this.bookings = bookings;
    }

    // Searches vehicles by text value in make or model.
    public ArrayList<Vehicle> searchVehicle(String keyword) {
        ArrayList<Vehicle> result = new ArrayList<>();
        if (keyword == null) {
            return result;
        }
        String lowerKeyword = keyword.toLowerCase();
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getMake().toLowerCase().contains(lowerKeyword)
                    || vehicle.getModel().toLowerCase().contains(lowerKeyword)) {
                result.add(vehicle);
            }
        }
        return result;
    }

    // Creates a booking for the given customer and vehicle.
    public Booking createBooking(Customer customer, Vehicle vehicle, Date pickupDate, Date returnDate) {
        if (customer == null) {
            throw new CustomerNotFoundException("Customer was not found for booking creation.");
        }
        if (vehicle == null) {
            throw new VehicleNotAvailableException("Vehicle was not found for booking creation.");
        }
        validateDateRange(pickupDate, returnDate);
        if (hasVehicleConflict(vehicle.getVehicleID(), pickupDate, returnDate, null)) {
            throw new BookingConflictException(
                    "Selected dates overlap with an existing booking for vehicle " + vehicle.getVehicleID() + ".");
        }
        vehicle.checkAvailability(pickupDate, returnDate);
        Booking booking = customer.createBooking(vehicle, pickupDate, returnDate);
        if (booking != null) {
            bookings.add(booking);
        }
        return booking;
    }

    // Modifies booking dates for a booking id.
    public boolean modifyBooking(int bookingID, Date newPickupDate, Date newReturnDate) {
        validateDateRange(newPickupDate, newReturnDate);
        for (Booking booking : bookings) {
            if (booking.getBookingID() == bookingID) {
                if (booking.getVehicle() != null
                        && hasVehicleConflict(booking.getVehicle().getVehicleID(), newPickupDate, newReturnDate,
                                bookingID)) {
                    throw new BookingConflictException(
                            "Selected dates overlap with an existing booking for vehicle "
                                    + booking.getVehicle().getVehicleID() + ".");
                }

                booking.setPickupDate(newPickupDate);
                booking.setReturnDate(newReturnDate);
                return true;
            }
        }
        throw new BookingNotFoundException("Booking with ID " + bookingID + " was not found.");
    }

    // Cancels a booking by id.
    public void cancelBooking(int bookingID) {
        for (Booking booking : bookings) {
            if (booking.getBookingID() == bookingID) {
                booking.cancelBooking();
                return;
            }
        }
        throw new BookingNotFoundException("Booking with ID " + bookingID + " was not found.");
    }

    // Checks date conflict for a vehicle id.
    public boolean checkConflict(int vehicleID, Date pickupDate, Date returnDate) {
        validateDateRange(pickupDate, returnDate);
        return hasVehicleConflict(vehicleID, pickupDate, returnDate, null);
    }

    // Checks overlap with existing bookings for one vehicle, used in checkConflict
    private boolean hasVehicleConflict(int vehicleID, Date pickupDate, Date returnDate, Integer ignoredBookingID) {
        for (Booking booking : bookings) {
            if (ignoredBookingID != null && booking.getBookingID() == ignoredBookingID) {
                continue;
            }
            if (booking.getVehicle() != null
                    && booking.getVehicle().getVehicleID() == vehicleID
                    && booking.checkConflict(pickupDate, returnDate)) {
                return true;
            }
        }
        return false;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    private void validateDateRange(Date pickupDate, Date returnDate) {
        if (pickupDate == null || returnDate == null) {
            throw new InvalidDateRangeException("Pickup and return dates are required.");
        }
        LocalDate pickup = pickupDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate dropoff = returnDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate today = LocalDate.now();
        if (dropoff.isBefore(pickup)) {
            throw new InvalidDateRangeException("Return date cannot be before pickup date.");
        }
        if (pickup.isBefore(today)) {
            throw new InvalidDateRangeException("Pickup date cannot be in the past.");
        }
    }
}
