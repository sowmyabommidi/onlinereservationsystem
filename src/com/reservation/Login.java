package com.reservation;
import java.sql.Connection;
public class Login {
    public static boolean login(String username, String password) {
        Connection con = DBConnection.getConnection();
        boolean status = false;

        try {
            if (con == null) {
                System.out.println("❌ Database connection failed!");
                return false;
            }

            // Option 1: Check in database (if you have a users table)
            /*
            String query = "SELECT * FROM users WHERE username=? AND password=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            status = rs.next();
            */

            // Option 2: Hardcoded login for testing
            if (username.equals("admin") && password.equals("admin123")) {
                status = true;
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
}

