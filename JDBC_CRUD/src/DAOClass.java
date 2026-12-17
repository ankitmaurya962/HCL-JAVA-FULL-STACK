package src;

import java.sql.*;

public class dbConnection {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/hcljdbc";
        String user = "root";
        String password = "ankit9956";

        try(Connection conn = DriverManager.getConnection(url, user, password)){
            System.out.println("Connected to database.");
            System.out.println(conn);

            Statement st = conn.createStatement();
            String query = "select * from student";
            ResultSet resultset = st.executeQuery(query);
            while (resultset.next()) {
                System.out.println(resultset.getInt("id"));
                System.out.println(resultset.getString("name"));
                System.out.println(resultset.getInt("marks"));
            }
        }catch(SQLException e) {
            System.out.println("Connection Failed! Check output console" + e.getMessage());
        }
    }
}
