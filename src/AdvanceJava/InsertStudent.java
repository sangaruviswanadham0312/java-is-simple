package AdvanceJava;

import java.sql.DriverManager;
import java.sql.PreparedStatement;

import com.sun.jdi.connect.spi.Connection;

public class InsertStudent {

    public static void main(String[] args) {

        try {
            // Step 1: Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Establish Connection
            Connection con = (Connection) DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/college",
                    "root",
                    "root"
            );

            // Step 3: Create SQL Query
            String query = "INSERT INTO student VALUES (?, ?, ?, ?)";

            // Step 4: Create PreparedStatement
            PreparedStatement ps = ((java.sql.Connection) con).prepareStatement(query);

            // Step 5: Set Values
            ps.setInt(1, 101);
            ps.setString(2, "Vishwa");
            ps.setInt(3, 22);
            ps.setString(4, "Java");

            // Step 6: Execute Query
            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Student details inserted successfully");
            }

            // Step 7: Close Connection
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}