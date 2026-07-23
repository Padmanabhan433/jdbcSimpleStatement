package jdbcAssignment;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Top10Employees {
	public static void main(String[] args) {


        String url =

                "jdbc:sqlserver://TNS-IT-DESKTOP\\SQLEXPRESS;"

              + "databaseName=EmployeePDDB;"

              + "integratedSecurity=true;"

              + "encrypt=true;"

              + "trustServerCertificate=true;";


        String query = "SELECT TOP 10 * FROM Employee";


        try (

            Connection con = DriverManager.getConnection(url);

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery(query)

        ) {


            System.out.println("=".repeat(70));

            System.out.printf("%-10s %-20s %-15s %-10s%n",

                    "ID", "NAME", "DEPARTMENT", "SALARY");

            System.out.println("=".repeat(70));


            while (rs.next()) {

                System.out.printf(

                    "%-10d %-20s %-15s %-10.2f%n",

                    rs.getInt("EmployeeID"),

                    rs.getString("EmployeeName"),

                    rs.getString("Department"),

                    rs.getDouble("Salary")

                );

            }


            System.out.println("=".repeat(70));


        } catch (SQLException e) {

            System.err.println("Database Error!");

            System.err.println("Message: " + e.getMessage());

            System.err.println("SQL State: " + e.getSQLState());

            System.err.println("Error Code: " + e.getErrorCode());

        }

    }
}
