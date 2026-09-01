package carRental.controller;

import carRental.entity.Booking;
import carRental.entity.Payment;
import carRental.enums.PaymentMethod;
import carRental.exception.BookingNotFoundException;
import carRental.exception.InvalidPaymentException;
import carRental.exception.PaymentFailedException;
import java.util.ArrayList;
import java.util.List;

public class PaymentController {
    private final List<Payment> payments;

    // Creates a payment controller with an empty payment list.
    public PaymentController() {
        this.payments = new ArrayList<>();
    }

    // Processes payment for a booking.
    public boolean processPayment(Booking booking, double amount, PaymentMethod paymentMethod) {
        if (booking == null) {
            throw new BookingNotFoundException("Booking was not found while processing payment.");
        }
        validatePaymentDetails(paymentMethod, amount);
        if (Math.abs(amount - booking.getTotalCost()) > 0.0001) {
            throw new InvalidPaymentException("Payment amount does not match the booking total.");
        }
        Payment payment = new Payment(payments.size() + 1, amount, paymentMethod, "Pending", booking);
        boolean success = payment.processPayment();
        if (!success) {
            throw new PaymentFailedException(
                    "Payment processing failed for booking " + booking.getBookingID() + ".");
        }
        payments.add(payment);
        generateInvoice(payment);
        sendConfirmation("Payment completed for booking " + booking.getBookingID());
        return true;
    }

    // Generates an invoice for a payment.
    public void generateInvoice(Payment payment) {
        if (payment != null) {
            payment.generateInvoice();
        }
    }

    // Validates payment details.
    public boolean validatePaymentDetails(PaymentMethod paymentMethod, double amount) {
        if (paymentMethod == null) {
            throw new InvalidPaymentException("Payment method is required.");
        }
        if (amount <= 0) {
            throw new InvalidPaymentException("Payment amount must be greater than zero.");
        }
        return true;
    }

    // Sends a confirmation message.
    public void sendConfirmation(String message) {
        String output = (message == null || message.isBlank()) ? "Payment confirmation sent." : message.trim();
        System.out.println(output);
    }

    public List<Payment> getPayments() {
        return payments;
    }
}
