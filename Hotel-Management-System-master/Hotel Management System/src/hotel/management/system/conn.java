package hotel.management.system;

import java.sql.*;

public class conn {
    Connection c;
    Statement s;

    public conn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hotelmanagementsystem",
                "root",
                ""
            );
            System.out.println("Connected to database");
            s = c.createStatement();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
