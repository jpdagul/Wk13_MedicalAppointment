package com.jp.week13.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.jp.week13.model.Appointment;

/*
 * @author - jp
 * @date - 2026-04-17
 * dao class.. inserts the hashed values into the appointment table
 */

public class AppointmentDao {

// method for inserting values to db using preparedstatement. 	
	public int registerAppointment(Appointment appt) throws ClassNotFoundException {

		// sql statement
		String INSERT_USERS_SQL = " INSERT INTO Appointment" + " ( pname, phone, email, symptoms, appt_date, department, gender, appt_time) VALUES "
				+ "(?, ?, ?, ?, ?, ?, ?, ?);";
		int result = 0;
		Class.forName("com.mysql.cj.jdbc.Driver");

		try (Connection connection = DriverManager.getConnection("jdbc:mysql://192.168.56.6:3306/app_security", "root",
				"password")) {
			// prepared statements..
			// app_security is schema name, root is user, pass as per ur db
			PreparedStatement ps = connection.prepareStatement(INSERT_USERS_SQL);
			ps.setString(1, appt.getPname());
			ps.setString(2, appt.getPhone());
			ps.setString(3, appt.getEmail());
			ps.setString(4, appt.getSymptoms());
			ps.setString(5, appt.getApptDate());
			ps.setString(6, appt.getDepartment());
			ps.setString(7, appt.getGender());
			ps.setString(8, appt.getApptTime());

			System.out.println(ps);
			result = ps.executeUpdate();
		} catch (SQLException e) {
			
			printSQLException(e);
		}
		return result;
	}

	private void printSQLException(SQLException ex) {
		for (Throwable e : ex) {
			if (e instanceof SQLException) {

				e.printStackTrace(System.err);
				System.err.println("SQLState: " + ((SQLException) e).getSQLState());
				System.err.println("Error Code: " + ((SQLException) e).getErrorCode());
				System.err.println("Message: " + e.getMessage());
				Throwable t = ex.getCause();
				while (t != null) {
					System.out.println("Cause: " + t);
					t = t.getCause();

				}
			}

		}

	}
}
