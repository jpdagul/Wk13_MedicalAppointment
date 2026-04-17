<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="ISO-8859-1">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Medical Appointment Form</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

	<div class="container py-4">
		<h1 class="text-center mb-4">Medical Appointment Form</h1>

		<div class="card shadow-sm mx-auto" style="max-width: 920px;">
			<div class="card-body p-4">
				<h2 class="h5 card-title text-center mb-3">Make an Appointment</h2>

				<% if (request.getParameter("error") != null) { %>
					<div class="alert alert-danger py-2 mb-3" role="alert">
						<%= request.getParameter("error") %>
					</div>
				<% } %>

				<form action="<%=request.getContextPath()%>/AppointmentServlet" method="post">
					<div class="row g-3">
						<div class="col-md-6">
							<div class="mb-3">
								<label class="form-label">Patient Name</label>
								<input type="text" class="form-control" name="pname" />
							</div>
							<div class="mb-3">
								<label class="form-label">Phone Number</label>
								<input type="text" class="form-control" name="phone" />
							</div>
							<div class="mb-3">
								<label class="form-label">Email</label>
								<input type="text" class="form-control" name="email" />
							</div>
							<div class="mb-md-0 mb-3">
								<label class="form-label">Symptoms</label>
								<input type="text" class="form-control" name="symptoms" />
							</div>
						</div>
						<div class="col-md-6">
							<div class="mb-3">
								<label class="form-label">Select Date</label>
								<input type="date" class="form-control" name="apptDate" />
							</div>
							<div class="mb-3">
								<label class="form-label">Department</label>
								<select class="form-select" name="department">
									<option>General</option>
									<option>Cardiology</option>
									<option>Pediatrics</option>
									<option>Neurology</option>
								</select>
							</div>
							<div class="mb-3">
								<label class="form-label">Gender</label>
								<select class="form-select" name="gender">
									<option>Male</option>
									<option>Female</option>
									<option>Other</option>
								</select>
							</div>
							<div class="mb-md-0 mb-3">
								<label class="form-label">Time</label>
								<input type="time" class="form-control" name="apptTime" />
							</div>
						</div>
					</div>
					<div class="text-center mt-4">
						<input type="submit" value="Make an appointment"
							class="btn btn-lg"
							style="background-color: orange; border-color: #e69500; color: #000;" />
					</div>
				</form>
			</div>
		</div>
	</div>

	<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
