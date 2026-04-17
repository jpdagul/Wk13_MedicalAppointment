package com.jp.week13.servlet;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.jp.week13.dao.Md5Hashing;
import com.jp.week13.dao.AppointmentDao;
import com.jp.week13.model.Appointment;

/*
 * @author - jp
 * @date - 2026-04-17
 * servlet.. reads form values, hashes them, then saves to db
 */

@WebServlet("/AppointmentServlet")
public class AppointmentServlet extends HttpServlet {
	
	private static final long serialVersionUID = 1L;

	private AppointmentDao apptDao;

	public void init() {
		apptDao = new AppointmentDao();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		Md5Hashing m1 = new Md5Hashing(); // object of the hashing class

		String pname = request.getParameter("pname");
		String phone = request.getParameter("phone");
		String email = request.getParameter("email");
		String symptoms = request.getParameter("symptoms");
		String apptDate = request.getParameter("apptDate");
		String department = request.getParameter("department");
		String gender = request.getParameter("gender");
		String apptTime = request.getParameter("apptTime");
		
		// server side validation..
		
		String err = null;
		
		if (pname == null || pname.trim().isEmpty()) err = "patient name is required";
		else if (phone == null || !phone.matches("[0-9]{10}")) err = "phone must be 10 digits";
		else if (email == null || !email.contains("@") || !email.contains(".")) err = "invalid email";
		else if (symptoms == null || symptoms.trim().isEmpty()) err = "symptoms is required";
		else if (apptDate == null || !apptDate.matches("\\d{4}-\\d{2}-\\d{2}")) err = "date format must be yyyy-MM-dd";
		else if (department == null || department.trim().isEmpty()) err = "department is required";
		else if (gender == null || gender.trim().isEmpty()) err = "gender is required";
		else if (apptTime == null || !apptTime.matches("\\d{2}:\\d{2}")) err = "time format must be HH:mm";
		
		if (err != null) {
			System.out.println("bad input.. " + err);
			response.sendRedirect("AppointmentForm.jsp?error=" + java.net.URLEncoder.encode(err, "UTF-8"));
			return;
		}
		

		Appointment appt = new Appointment();
	// appointment object
		
		// hashing all the fields before saving..
		
		String hashPname = m1.getMd5(pname);
		String hashPhone = m1.getMd5(phone);
		String hashEmail = m1.getMd5(email);
		String hashSymptoms = m1.getMd5(symptoms);
		String hashApptDate = m1.getMd5(apptDate);
		String hashDepartment = m1.getMd5(department);
		String hashGender = m1.getMd5(gender);
		String hashApptTime = m1.getMd5(apptTime);
		
		System.out.println(hashPname);
 		
		appt.setPname(hashPname);
		appt.setPhone(hashPhone);
		appt.setEmail(hashEmail);
		appt.setSymptoms(hashSymptoms);
		appt.setApptDate(hashApptDate);
		appt.setDepartment(hashDepartment);
		appt.setGender(hashGender);
		appt.setApptTime(hashApptTime);
	// data gets stored as hashed

		try {
			
			apptDao.registerAppointment(appt);  // crud insert
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		response.sendRedirect("AppointmentInfo.jsp");
	}

}
