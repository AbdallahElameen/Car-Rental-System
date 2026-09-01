package carRental;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DeleteOperation {
    public static void main(String[] args) {
        String connectionURL = "jdbc:derby://localhost:1527/Car_Rental";

        try {
            Connection conn = DriverManager.getConnection(connectionURL, "CarRental", "1234");
            Statement st = conn.createStatement();

            String sql1 = "DELETE FROM RENTALRETURN WHERE returnID=1";
            st.executeUpdate(sql1);

            String sql2 = "DELETE FROM PAYMENT WHERE paymentID=1";
            st.executeUpdate(sql2);

            String sql3 = "DELETE FROM BOOKING WHERE bookingID=1";
            st.executeUpdate(sql3);

            String sql4 = "DELETE FROM VEHICLE WHERE vehicleID=1";
            st.executeUpdate(sql4);

            String sql5 = "DELETE FROM STAFF WHERE staffID=10";
            st.executeUpdate(sql5);

            String sql6 = "DELETE FROM CUSTOMER WHERE customerID=1";
            st.executeUpdate(sql6);

            String sql7 = "DELETE FROM USERACCOUNT WHERE userID=1";
            st.executeUpdate(sql7);

            st.close();
            conn.close();

            System.out.println("Delete completed successfully!");
        } catch (SQLException ex) {
            System.out.println("Delete failed!");
            ex.printStackTrace();
        }
    }
}
