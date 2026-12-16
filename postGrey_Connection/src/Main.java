import java.sql.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    String url = "jdbc:postgresql://localhost:5432/postgres";
    String user = "postgres";
    String password = "ankit9956";

    try {
        Connection con = DriverManager.getConnection(
                url, user, password
        );

        System.out.println("Connected Successfully!");

        String query = "SELECT * FROM students";

        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery(query);

        while (rs.next()) {
            System.out.println("ID: " + rs.getInt("id"));
            System.out.println("Name: " + rs.getString("name"));
            System.out.println("Age: " + rs.getInt("age"));
        }

        con.close();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}
