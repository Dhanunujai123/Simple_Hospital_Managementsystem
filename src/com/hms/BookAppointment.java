
package com.hms;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;




public class BookAppointment {
	
	Scanner scanner = new Scanner(System.in);
	private Connection connection;
	private Patient patient;
	private Doctor doctor;

	public BookAppointment(Connection connection, Patient patient, Doctor doctor) {
		this.connection = connection;
		this.patient = patient;
		this.doctor = doctor;
	}

	public void bookAppointment() throws SQLException {
		System.out.print("Enter Patient id: ");
		int patientId = scanner.nextInt();

		System.out.print("Enter Doctor id: ");
		int doctorId = scanner.nextInt();

		System.out.print("Enter appointment date (yyyy-mm-dd): ");
		String appointmentDate = scanner.next();

		if (!patient.getPatientById(patientId)) {
			System.out.println("\n PLEASE provide valid patient id");
			return;
		}

		if (!doctor.getDoctorById(doctorId)) {
			System.out.println("\n PLEASE provide valid doctor id");
			return;
		}

		if (!checkAvailability(connection, doctorId, appointmentDate)) {
			System.out.println("\n Doctor not available on that date.");
			return;
		}

		String query = "INSERT INTO appointment (patient_id, doctor_id, appointment_date) VALUES (?, ?, ?)";
		try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
			preparedStatement.setInt(1, patientId);
			preparedStatement.setInt(2, doctorId);
			preparedStatement.setString(3, appointmentDate);

			if (preparedStatement.executeUpdate() > 0) {
				System.out.println("\n Appointment booked successfully.");
			} else {
				System.out.println("\n Failed to book appointment.");
			}
		}
	}

	public boolean checkAvailability(Connection connection, int doctorId, String appointmentDate) throws SQLException {
		String query = "SELECT COUNT(1) FROM appointment WHERE doctor_id = ? AND appointment_date = ?";
		try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
			preparedStatement.setInt(1, doctorId);
			preparedStatement.setString(2, appointmentDate);

			try (ResultSet resultSet = preparedStatement.executeQuery()) {
				if (resultSet.next()) {
					// if count == 0 → doctor is available
					return resultSet.getInt(1) == 0;
				}
			}
		}
		return false;
	}
}
