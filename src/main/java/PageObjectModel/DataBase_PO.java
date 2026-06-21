package PageObjectModel;

import Common.CommonHelper;

import java.sql.*;

public class DataBase_PO extends CommonHelper {

    private final String dbUrl = "jdbc:postgresql://localhost:5432/demo";
    private final String username = "postgres";
    private final String password = "2307";

    public void getDataBaseConnection(){
        try (Connection connection = DriverManager.getConnection(dbUrl, username, password);
             Statement statement = connection.createStatement()) {
            System.out.println("Successfully connected to PostgreSQL Database!");
            String sqlQuery = "select * from public.student order by rollno ASC";
            try (ResultSet resultSet = statement.executeQuery(sqlQuery)) {
                System.out.println("\n--- Query Execution Results ---");
                while (resultSet.next()) {
                    int id = resultSet.getInt("rollno");
                    String name = resultSet.getString("name");
                    int marks = resultSet.getInt("marks");
                    System.out.println("ID: " + id + " | Name: " + name + " | Marks: " + marks);
                }
            }

        } catch (SQLException e) {
            System.err.println("Database connection or execution failed!");
            e.printStackTrace();
        }
    }
}
