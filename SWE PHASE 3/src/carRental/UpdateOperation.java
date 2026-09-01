package carRental;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class UpdateOperation {
    public static void main(String[] args) {
        String connectionURL = "jdbc:derby://localhost:1527/Car_Rental";

        try {
            Connection conn = DriverManager.getConnection(connectionURL, "CarRental", "1234");
            Statement st = conn.createStatement();

            String sql1 = "UPDATE USERACCOUNT "
                    + "SET phoneNumber='01099999999' "
                    + "WHERE userID=1";
            st.executeUpdate(sql1);

            String sql2 = "UPDATE CUSTOMER "
                    + "SET age=27 "
                    + "WHERE customerID=1";
            st.executeUpdate(sql2);

            String sql3 = "UPDATE STAFF "
                    + "SET role='Senior Fleet Manager' "
                    + "WHERE staffID=10";
            st.executeUpdate(sql3);

            String sql4 = "UPDATE VEHICLE "
                    + "SET dailyRate=130, status='RENTED' "
                    + "WHERE vehicleID=1";
            st.executeUpdate(sql4);

            String sql5 = "UPDATE BOOKING "
                    + "SET status='CONFIRMED', totalCost=520 "
                    + "WHERE bookingID=1";
            st.executeUpdate(sql5);

            String sql6 = "UPDATE PAYMENT "
                    + "SET amount=520, invoiceText='INV-1 updated' "
                    + "WHERE paymentID=1";
            st.executeUpdate(sql6);

            String sql7 = "UPDATE RENTALRETURN "
                    + "SET milesDriven=190, finalCost=567.5 "
                    + "WHERE returnID=1";
            st.executeUpdate(sql7);

            st.close();
            conn.close();

            System.out.println("Update completed successfully!");
        } catch (SQLException ex) {
            System.out.println("Update failed!");
            ex.printStackTrace();
        }
    }
}
