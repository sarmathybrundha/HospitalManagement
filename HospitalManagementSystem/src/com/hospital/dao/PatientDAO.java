package com.hospital.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.hospital.db.DBConnection;
import com.hospital.model.Patient;

public class PatientDAO {
	 public void addPatient(Patient p) {
	        try {
	            Connection con = DBConnection.getConnection();
	            String query = "INSERT INTO patients(name, age, disease) VALUES (?, ?, ?)";
	            PreparedStatement ps = con.prepareStatement(query);

	            ps.setString(1, p.getName());
	            ps.setInt(2, p.getAge());
	            ps.setString(3, p.getDisease());

	            ps.executeUpdate();
	            System.out.println("Patient Added Successfully");

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    // View Patients
	    public void viewPatients() {
	        try {
	            Connection con = DBConnection.getConnection();
	            String query = "SELECT * FROM patients";
	            PreparedStatement ps = con.prepareStatement(query);
	            ResultSet rs = ps.executeQuery();

	            while (rs.next()) {
	                System.out.println(
	                    rs.getInt("id") + " | " +
	                    rs.getString("name") + " | " +
	                    rs.getInt("age") + " | " +
	                    rs.getString("disease")
	                );
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

}
