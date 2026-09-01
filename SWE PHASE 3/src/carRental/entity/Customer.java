package carRental.entity;

import carRental.exception.InvalidDateRangeException;
import carRental.exception.VehicleNotAvailableException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class Customer extends User {
    private int customerID;
    private String driversLicense;
    private int age;
    private ArrayList<Booking> bookings;
    // <vehicleID, rating>
    private Map<Integer, Integer> vehicleRatings;

    // Creates a customer record.
    public Customer(int customerID, String driversLicense, String name, int age) {
        super(customerID, "customer" + customerID, "", name, "customer" + customerID + "@mail.com");
        this.customerID = customerID;
        this.driversLicense = driversLicense;
        this.age = age;
        this.bookings = new ArrayList<>();
        this.vehicleRatings = new HashMap<>();
    }

    // Creates a booking for this customer.
    public Booking createBooking(Vehicle vehicle, Date pickupDate, Date returnDate) {
        if (vehicle == null) {
            throw new VehicleNotAvailableException("Vehicle was not found.");
        }
        validateDateRange(pickupDate, returnDate);
        if (!validateEligibility()) {
            return null;
        }
        vehicle.checkAvailability(pickupDate, returnDate);
        return new Booking(bookings.size() + 1, this, vehicle, pickupDate, returnDate);
    }

    // Cancels a booking by id.
    public void cancelBooking(int bookingID) {
        for (Booking booking : bookings) {
            if (booking.getBookingID() == bookingID) {
                booking.cancelBooking();
                return;
            }
        }
    }

    public void modifyBooking(int bookingID, Date newPickupDate, Date newReturnDate) {
        for (Booking booking : bookings) {
            if (booking.getBookingID() == bookingID) {
                booking.setPickupDate(newPickupDate);
                booking.setReturnDate(newReturnDate);
                return;
            }
        }
    }

    // Checks if this customer can make bookings.
    public boolean validateEligibility() {
        return age >= 18 && driversLicense != null && !driversLicense.isBlank();
    }

    // Returns the booking history for this customer.
    public ArrayList<Booking> viewBookingHistory() {
        return new ArrayList<>(bookings);
    }

    // Saves a rating for a vehicle.
    public void rateVehicle(int vehicleID, int rating) {
        if (vehicleID <= 0 || rating < 1 || rating > 5) {
            return;
        }
        for (Booking booking : bookings) {
            if (booking.getVehicle() != null
                    && booking.getVehicle().getVehicleID() == vehicleID) {
                vehicleRatings.put(vehicleID, rating);
                return;
            }
        }
    }

    public int getCustomerID() {
        return customerID;
    }

    public void setCustomerID(int customerID) {
        this.customerID = customerID;
    }

    public String getDriversLicense() {
        return driversLicense;
    }

    public void setDriversLicense(String driversLicense) {
        this.driversLicense = driversLicense;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public ArrayList<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(ArrayList<Booking> bookings) {
        for (Booking booking : new ArrayList<>(this.bookings)) {
            removeBooking(booking);
        }
        if (bookings != null) {
            for (Booking booking : bookings) {
                addBooking(booking);
            }
        }
    }

    public void addBooking(Booking booking) {
        if (booking == null) {
            return;
        }
        if (!bookings.contains(booking)) {
            bookings.add(booking);
        }
        if (booking.getCustomer() != this) {
            booking.setCustomer(this);
        }
    }

    public void removeBooking(Booking booking) {
        if (booking == null) {
            return;
        }
        if (bookings.remove(booking) && booking.getCustomer() == this) {
            booking.setCustomer(null);
        }
    }

    public Map<Integer, Integer> getVehicleRatings() {
        return new HashMap<>(vehicleRatings);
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
