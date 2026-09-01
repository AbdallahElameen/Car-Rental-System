package carRental.entity;

import carRental.enums.PaymentMethod;
import java.util.Date;

public class Payment {
    private int paymentID;
    private double amount;
    private Date paymentDate;
    private PaymentMethod paymentMethod;
    private String status;
    private String invoiceText;
    private String confirmationMessage;
    private Booking booking;

    // Creates a payment record with enum payment method.
    public Payment(int paymentID, double amount, PaymentMethod paymentMethod, String status) {
        this(paymentID, amount, paymentMethod, status, null);
    }

    // Creates a payment record and optionally connects it to one booking.
    public Payment(int paymentID, double amount, PaymentMethod paymentMethod, String status, Booking booking) {
        this.paymentID = paymentID;
        this.amount = amount;
        this.paymentDate = new Date();
        this.paymentMethod = paymentMethod;
        this.status = status;
        this.invoiceText = "";
        this.confirmationMessage = "";
        this.booking = null;
        setBooking(booking);
    }

    // Processes the payment and updates its status.
    public boolean processPayment() {
        boolean valid = validatePaymentInfo();
        this.status = valid ? "Completed" : "Failed";
        return valid;
    }

    // Generates a payment invoice.
    public void generateInvoice() {
        this.invoiceText = "INV-" + paymentID
                + " | Amount: " + amount
                + " | Method: " + paymentMethod
                + " | Status: " + status
                + " | Date: " + paymentDate;
    }

    // Validates the stored payment information.
    public boolean validatePaymentInfo() {
        return amount > 0 && paymentMethod != null;
    }

    // Sends a payment confirmation message.
    public void sendConfirmation(String message) {
        if (message == null || message.isBlank()) {
            this.confirmationMessage = "Payment confirmation sent.";
            return;
        }
        this.confirmationMessage = message.trim();
    }

    public int getPaymentID() {
        return paymentID;
    }

    public void setPaymentID(int paymentID) {
        this.paymentID = paymentID;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Date getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(Date paymentDate) {
        this.paymentDate = paymentDate;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getInvoiceText() {
        return invoiceText;
    }

    public String getConfirmationMessage() {
        return confirmationMessage;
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
        if (previousBooking != null && previousBooking.getPayment() == this) {
            previousBooking.setPayment(null);
        }
        if (booking != null && booking.getPayment() != this) {
            booking.setPayment(this);
        }
    }
}
