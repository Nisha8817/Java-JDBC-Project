package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {
    
    private static final String URL = "jdbc:mysql://localhost:3306/demo";
   // private static final String USER = "root";      
  //  private static final String PASSWORD = "Admin@123";
    private static final String USER = System.getenv("DB_USER");       
    private static final String PASSWORD = System.getenv("DB_PASSWORD");


    public static void main(String[] args) {
        // Automatically registers the modern driver class "com.mysql.cj.jdbc.Driver"
        System.out.println("Attempting to connect to the database...");

        // Use try-with-resources to automatically close connections
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement statement = connection.createStatement()) {
            
            System.out.println("Connection successful!");

            // Execute a simple query against the table created in Workbench
            String selectSql = "SELECT * FROM employees";
            try (ResultSet resultSet = statement.executeQuery(selectSql)) {
                
                System.out.println("\n--- Data retrieved from MySQL Workbench Table ---");
                while (resultSet.next()) {
                    int id = resultSet.getInt("id");
                    String name = resultSet.getString("name");
                    String role = resultSet.getString("role");
                    double salary = resultSet.getDouble("salary");
                    
                    System.out.printf("ID: %d | Name: %s | Role: %s | Salary: $%.2f%n", id, name, role, salary);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Database connection error or SQL execution failed.");
            e.printStackTrace();
        }
    }
}

