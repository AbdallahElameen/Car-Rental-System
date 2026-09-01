package carRental;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static void main(String[] args) {
        try {
            Connection conn = DriverManager.getConnection(
                "jdbc:derby://localhost:1527/Car_Rental",
                "CarRental",
                "1234"
            );

            System.out.println("Connected Successfully!");
            conn.close();

        } catch (Exception e) {
            System.out.println("Connection Failed!");
            e.printStackTrace();
        }
    }
}
