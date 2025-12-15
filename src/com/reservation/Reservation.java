package com.reservation;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.text.SimpleDateFormat;
import java.util.Scanner;

public class Reservation {
    public static void reserveTicket(Scanner sc) {
        try {
            Connection con = DBConnection.getConnection();
            if (con == null) {
                System.out.println("❌ Database connection failed!");
                return;
            }

            System.out.print("Enter Passenger Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Train Number: ");
            int trainNo = sc.nextInt();
            sc.nextLine(); // clear buffer

            System.out.print("Enter Train Name: ");
            String trainName = sc.nextLine();

            System.out.print("Enter Class Type: ");
            String classType = sc.nextLine();

            System.out.print("Enter Date of Journey (DD-MM-YYYY): ");
            String dateInput = sc.nextLine();

            // Convert to MySQL DATE format
            java.sql.Date sqlDate = null;
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
                java.util.Date utilDate = sdf.parse(dateInput);
                sqlDate = new java.sql.Date(utilDate.getTime());
            } catch (Exception e) {
                System.out.println("⚠️ Invalid date format! Please use DD-MM-YYYY.");
                return;
            }

            System.out.print("From (Source): ");
            String from = sc.nextLine();
            System.out.print("To (Destination): ");
            String to = sc.nextLine();

            // ✅ FIXED QUERY (removed extra comma)
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO reservations (name, train_no, train_name, class_type, journey_date ,from_place ,to_place) VALUES (?, ?, ?, ?, ?, ?, ?)"
            );

            ps.setString(1, name);
            ps.setInt(2, trainNo);
            ps.setString(3, trainName);
            ps.setString(4, classType);
            ps.setDate(5, sqlDate);
            ps.setString(6, from);
            ps.setString(7, to);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Ticket Reserved Successfully!");
            } else {
                System.out.println("❌ Reservation Failed!");
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

