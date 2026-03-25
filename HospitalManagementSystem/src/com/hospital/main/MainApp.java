package com.hospital.main;
import java.util.Scanner;

import com.hospital.dao.PatientDAO;
import com.hospital.model.Patient;
public class MainApp {

	public static void main(String[] args) {
		  Scanner sc = new Scanner(System.in);
	        PatientDAO dao = new PatientDAO();

	        while (true) {
	            System.out.println("\n1. Add Patient");
	            System.out.println("2. View Patients");
	            System.out.println("3. Exit");

	            System.out.print("Enter choice: ");
	            int ch = sc.nextInt();

	            switch (ch) {

	                case 1:
	                    sc.nextLine(); // clear buffer

	                    System.out.print("Enter Name: ");
	                    String name = sc.nextLine();

	                    System.out.print("Enter Age: ");
	                    int age = sc.nextInt();

	                    sc.nextLine();

	                    System.out.print("Enter Disease: ");
	                    String disease = sc.nextLine();

	                    Patient p = new Patient(name, age, disease);
	                    dao.addPatient(p);
	                    break;

	                case 2:
	                    dao.viewPatients();
	                    break;

	                case 3:
	                    System.exit(0);
	                    break;

	                default:
	                    System.out.println("Invalid choice");
	            }
	        }
	    }
	}
	
