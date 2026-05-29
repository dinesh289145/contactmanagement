package dao;

import db.DBConnection;
import model.Contact;

import java.sql.*;

public class ContactDAO {

    Connection con = DBConnection.getConnection();

    // Add Contact
    public void addContact(Contact c) {

        try {

            String query =
                    "INSERT INTO contacts(name, phone) VALUES(?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, c.getName());
            ps.setString(2, c.getPhone());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Contact Added Successfully");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Search Contact
    public void searchContact(String name) {

        try {

            String query =
                    "SELECT * FROM contacts WHERE name=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("ID : " + rs.getInt("id"));
                System.out.println("Name : " + rs.getString("name"));
                System.out.println("Phone : " + rs.getString("phone"));

            } else {
                System.out.println("Contact Not Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete Contact
    public void deleteContact(String name) {

        try {

            String query =
                    "DELETE FROM contacts WHERE name=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Contact Deleted");
            } else {
                System.out.println("Contact Not Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Update Number
    public void updateNumber(String name, String phone) {

        try {

            String query =
                    "UPDATE contacts SET phone=? WHERE name=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, phone);
            ps.setString(2, name);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Phone Number Updated");
            } else {
                System.out.println("Contact Not Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}