package controller;

import dao.AppointmentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/AddAppointmentServlet")
public class AddAppointmentServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String patientName = request.getParameter("patientName");
        String appointmentDate = request.getParameter("appointmentDate");
        String appointmentTime = request.getParameter("appointmentTime");
        String doctorName = request.getParameter("doctorName");
        String reason = request.getParameter("reason");

        AppointmentDAO dao = new AppointmentDAO();

        boolean result = dao.addAppointment(
                patientName,
                appointmentDate,
                appointmentTime,
                doctorName,
                reason
        );

        if (result) {
            response.sendRedirect("appointments.jsp");
        } else {
            response.getWriter().println("Failed to add appointment.");
        }
    }
}
