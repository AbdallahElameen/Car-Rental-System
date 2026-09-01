package carRental.controller;

import carRental.entity.Booking;
import carRental.entity.RentalReturn;
import carRental.exception.BookingNotFoundException;
import java.util.ArrayList;
import java.util.List;

public class RentalReturnController {
    private final List<Booking> bookings;
    private final List<RentalReturn> rentalReturns;

    // Creates a rental return controller with empty lists.
    public RentalReturnController() {
        this.bookings = new ArrayList<>();
        this.rentalReturns = new ArrayList<>();
    }

    // Creates a rental return controller with existing booking list.
    public RentalReturnController(List<Booking> bookings) {
        this.bookings = bookings;
        this.rentalReturns = new ArrayList<>();
    }

    // Processes a vehicle return using booking id.
    public RentalReturn processReturn(int bookingID, double milesDriven, String damageReport) {
        for (Booking booking : bookings) {
            if (booking.getBookingID() == bookingID) {
                RentalReturn rentalReturn = new RentalReturn(rentalReturns.size() + 1, booking, milesDriven);
                rentalReturn.recordDamage(damageReport);
                rentalReturns.add(rentalReturn);
                return rentalReturn;
            }
        }
        throw new BookingNotFoundException(
                "Booking with ID " + bookingID + " was not found for rental return processing.");
    }


    // Calculates final cost for a return id.
    public double calculateFinalCost(int returnID) {
        for (RentalReturn rentalReturn : rentalReturns) {
            if (rentalReturn.getReturnID() == returnID) {
                return rentalReturn.calculateFinalCost();
            }
        }
        throw new BookingNotFoundException(
                "Rental return with ID " + returnID + " was not found for final cost calculation.");
    }

    // Flags maintenance for a return id.
    public void flagMaintenance(int returnID) {
        for (RentalReturn rentalReturn : rentalReturns) {
            if (rentalReturn.getReturnID() == returnID) {
                rentalReturn.flagForMaintenance();
                return;
            }
        }
    }

    // Closes the rental record for a return id.
    public void closeRentalRecord(int returnID) {
        for (RentalReturn rentalReturn : rentalReturns) {
            if (rentalReturn.getReturnID() == returnID) {
                rentalReturn.closeRecord();
                return;
            }
        }
    }

    public List<RentalReturn> getRentalReturns() {
        return rentalReturns;
    }
}
