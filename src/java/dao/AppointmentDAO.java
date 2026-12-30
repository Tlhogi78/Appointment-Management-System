package dao;

import model.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AppointmentDAO {

    public boolean addAppointment(String patientName,
            String appointmentDate,
            String appointmentTime,
            String doctorName,
            String reason) {

        String sql = "INSERT INTO appointments "
                + "(patient_name, appointment_date, appointment_time, doctor_name, reason) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, patientName);
            statement.setString(2, appointmentDate);
            statement.setString(3, appointmentTime);
            statement.setString(4, doctorName);
            statement.setString(5, reason);

            int rowsInserted = statement.executeUpdate();

            return rowsInserted > 0;

        } catch (SQLException e) {
            System.out.println("Error adding appointment: " + e.getMessage());
            return false;
        }
    }
    public void viewAppointments() {

        String sql = "SELECT * FROM appointments";

        try (Connection connection = DBConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql); java.sql.ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                System.out.println("ID: " + resultSet.getInt("id"));
                System.out.println("Patient: " + resultSet.getString("patient_name"));
                System.out.println("Date: " + resultSet.getDate("appointment_date"));
                System.out.println("Time: " + resultSet.getTime("appointment_time"));
                System.out.println("Doctor: " + resultSet.getString("doctor_name"));
                System.out.println("Reason: " + resultSet.getString("reason"));
                System.out.println("-----------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Error viewing appointments: " + e.getMessage());
        }
    }
}
