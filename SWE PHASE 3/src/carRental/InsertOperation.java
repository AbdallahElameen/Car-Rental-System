package carRental;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertOperation {
    public static void main(String[] args) {
        String connectionURL = "jdbc:derby://localhost:1527/Car_Rental";

        try {
            Connection conn = DriverManager.getConnection(connectionURL, "CarRental", "1234");
            Statement st = conn.createStatement();

            String sql1 = "INSERT INTO USERACCOUNT "
                    + "(userID, username, password, name, email, phoneNumber, loggedIn) "
                    + "VALUES (1, 'customer1', '1234', 'Ali Ahmed', 'ali@mail.com', '01000000000', 0)";
            st.executeUpdate(sql1);

            String sql2 = "INSERT INTO CUSTOMER "
                    + "(customerID, driversLicense, age) "
                    + "VALUES (1, 'DL-101-AB', 26)";
            st.executeUpdate(sql2);

            String sql3 = "INSERT INTO STAFF "
                    + "(staffID, role, name, username, password, email, phoneNumber) "
                    + "VALUES (10, 'Fleet Manager', 'Samir', 'staff10', '1234', 'staff10@mail.com', '01111111111')";
            st.executeUpdate(sql3);

            String sql4 = "INSERT INTO VEHICLE "
                    + "(vehicleID, make, model, dailyRate, description, category, status, offerID, managedByStaffID, currentBookingID) "
                    + "VALUES (1, 'Toyota', 'Corolla', 120, 'Fuel efficient sedan', 'SEDAN', 'AVAILABLE', NULL, 10, NULL)";
            st.executeUpdate(sql4);

            String sql5 = "INSERT INTO BOOKING "
                    + "(bookingID, customerID, vehicleID, pickupDate, returnDate, status, totalCost) "
                    + "VALUES (1, 1, 1, DATE('2026-05-01'), DATE('2026-05-05'), 'PENDING', 480)";
            st.executeUpdate(sql5);

            String sql6 = "INSERT INTO PAYMENT "
                    + "(paymentID, amount, paymentDate, paymentMethod, status, invoiceText, confirmationMessage, bookingID) "
                    + "VALUES (1, 480, CURRENT_TIMESTAMP, 'CREDIT_CARD', 'Completed', 'INV-1', 'Payment completed', 1)";
            st.executeUpdate(sql6);

            String sql7 = "INSERT INTO RENTALRETURN "
                    + "(returnID, bookingID, milesDriven, damageReport, maintenanceReq, finalCost) "
                    + "VALUES (1, 1, 180, 'No damage', 0, 525)";
            st.executeUpdate(sql7);

            st.close();
            conn.close();

            System.out.println("Insert completed successfully!");
        } catch (SQLException ex) {
            System.out.println("Insert failed!");
            ex.printStackTrace();
        }
    }
}
