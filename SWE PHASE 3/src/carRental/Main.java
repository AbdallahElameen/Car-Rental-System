package carRental;

import carRental.controller.BookingController;
import carRental.controller.FleetController;
import carRental.controller.PaymentController;
import carRental.controller.RentalReturnController;
import carRental.entity.Booking;
import carRental.entity.Customer;
import carRental.entity.RentalReturn;
import carRental.entity.SeasonalOffer;
import carRental.entity.Staff;
import carRental.entity.Vehicle;
import carRental.enums.PaymentMethod;
import carRental.enums.VehicleCategory;
import carRental.exception.BookingConflictException;
import carRental.exception.InvalidPaymentException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;



public class Main {
        public static void main(String[] args) {
                printHeader("Car Rental System Smoke Test");

                FleetController fleetController = new FleetController();
                List<Booking> bookings = new ArrayList<>();
                BookingController bookingController = new BookingController(fleetController.getVehicles(), bookings);
                PaymentController paymentController = new PaymentController();
                RentalReturnController rentalReturnController = new RentalReturnController(bookings);

                Vehicle vehicle1 = new Vehicle(1, "Toyota", "Corolla", VehicleCategory.SEDAN);
                Vehicle vehicle2 = new Vehicle(2, "Honda", "CR-V", VehicleCategory.SUV);
                fleetController.addVehicle(vehicle1);
                fleetController.addVehicle(vehicle2);

                fleetController.updateListing(1, "Toyota Corolla - fuel efficient", 120.0);
                SeasonalOffer offer = new SeasonalOffer(
                                1,
                                0.10,
                                toDate(LocalDate.now().minusDays(1)),
                                toDate(LocalDate.now().plusDays(30)));
                fleetController.setSeasonalRate(1, offer);

                Staff fleetManager = new Staff(10, "Fleet Manager", "Samir");
                fleetManager.manageFleet(vehicle1);
                fleetManager.manageFleet(vehicle2);

                Customer customer1 = new Customer(1, "DL-101-AB", "Ali", 26);
                Customer customer2 = new Customer(2, "DL-202-CD", "Mona", 31);

                printHeader("Search");
                List<Vehicle> searchResult = bookingController.searchVehicle("toy");
                System.out.println("Search for 'toy' returned " + searchResult.size() + " vehicle(s).");

                LocalDate pickupLocal = LocalDate.now().plusDays(1);
                LocalDate returnLocal = LocalDate.now().plusDays(4);
                Date pickupDate = toDate(pickupLocal);
                Date returnDate = toDate(returnLocal);

                printHeader("Booking Flow");
                Booking booking = bookingController.createBooking(customer1, vehicle1, pickupDate, returnDate);
                booking.confirmBooking();
                System.out.println("Booking created with ID " + booking.getBookingID());
                System.out.println("Booking status after confirmation: " + booking.getStatus());

                bookingController.modifyBooking(
                                booking.getBookingID(),
                                pickupDate,
                                toDate(LocalDate.now().plusDays(5)));
                System.out.println("Booking modified. New total cost: " + booking.getTotalCost());

                printHeader("Conflict Check");
                try {
                        bookingController.createBooking(customer2, vehicle1, pickupDate, returnDate);
                        System.out.println("Unexpected: conflict booking was allowed.");
                } catch (BookingConflictException ex) {
                        System.out.println("Expected conflict caught: " + ex.getMessage());
                }

                printHeader("Payment Flow");
                try {
                        paymentController.processPayment(booking, booking.getTotalCost() - 1,
                                        PaymentMethod.CREDIT_CARD);
                        System.out.println("Unexpected: incorrect payment amount was accepted.");
                } catch (InvalidPaymentException ex) {
                        System.out.println("Expected payment validation caught: " + ex.getMessage());
                }
                paymentController.processPayment(booking, booking.getTotalCost(), PaymentMethod.CREDIT_CARD);
                System.out.println("Payment status: " + booking.getPayment().getStatus());

                printHeader("Return Flow");
                RentalReturn rentalReturn = rentalReturnController.processReturn(booking.getBookingID(), 180.0,
                                "Minor scratch");
                rentalReturnController.flagMaintenance(rentalReturn.getReturnID());
                rentalReturnController.closeRentalRecord(rentalReturn.getReturnID());

                System.out.println("Return record ID: " + rentalReturn.getReturnID());
                System.out.println("Final return cost: " + rentalReturn.getFinalCost());
                System.out.println("Maintenance required: " + rentalReturn.isMaintenanceReq());

                printHeader("Final Summary");
                System.out.println("Vehicles in fleet: " + fleetController.getVehicles().size());
                System.out.println("Total bookings stored: " + bookingController.getBookings().size());
                System.out.println("Total payments stored: " + paymentController.getPayments().size());
                System.out.println("Total returns stored: " + rentalReturnController.getRentalReturns().size());
                System.out.println("Vehicle 1 status: " + vehicle1.getStatus());
                System.out.println("Booking final status: " + booking.getStatus());
        }

        private static Date toDate(LocalDate localDate) {
                return Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
        }

        private static void printHeader(String title) {
                System.out.println();
                System.out.println("=== " + title + " ===");
        }
}
