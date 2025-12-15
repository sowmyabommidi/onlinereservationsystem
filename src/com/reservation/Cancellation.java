package com.reservation;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;
import com.reservation.DBConnection;

public class Cancellation {
    public static void cancelTicket(Scanner sc) {
        try {
            Connection con = DBConnection.getConnection();
            if (con == null) {
                System.out.println("❌ Database connection failed!");
                return;
            }

            System.out.print("Enter PNR (Reservation ID) to cancel: ");
            int pnr = sc.nextInt();

            PreparedStatement ps = con.prepareStatement("SELECT * FROM reservations WHERE id=?");
            ps.setInt(1, pnr);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                System.out.println("\nPassenger Name: " + rs.getString("name"));
                System.out.println("Train: " + rs.getString("train_name"));
                System.out.println("Journey Date: " + rs.getDate("journey_date"));
                System.out.print("Confirm cancellation (Y/N): ");
                String confirm = sc.next();

                if (confirm.equalsIgnoreCase("Y")) {
                    PreparedStatement ps2 = con.prepareStatement("DELETE FROM reservations WHERE id=?");
                    ps2.setInt(1, pnr);
                    int rows = ps2.executeUpdate();

                    if (rows > 0)
                        System.out.println("✅ Ticket Cancelled Successfully!");
                    else
                        System.out.println("❌ Cancellation Failed!");
                } else {
                    System.out.println("❌ Cancellation Aborted!");
                }
            } else {
                System.out.println("⚠️ No record found for PNR: " + pnr);
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


