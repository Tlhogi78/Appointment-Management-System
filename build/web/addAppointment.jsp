<!DOCTYPE html>
<html>
    <head>
        <title>Add Appointment</title>
    </head>
    <body>

        <h1>Add New Appointment</h1>

        <form action="AddAppointmentServlet" method="post">

            <label>Patient Name:</label>
            <input type="text" name="patientName" required>
            <br><br>

            <label>Appointment Date:</label>
            <input type="date" name="appointmentDate" required>
            <br><br>

            <label>Appointment Time:</label>
            <input type="time" name="appointmentTime" required>
            <br><br>

            <label>Doctor Name:</label>
            <input type="text" name="doctorName" required>
            <br><br>

            <label>Reason:</label>
            <input type="text" name="reason" required>
            <br><br>

            <input type="submit" value="Book Appointment">

        </form>
        <br><br>

        <a href="appointments.jsp">View All Appointments</a>

    </body>
</html>
