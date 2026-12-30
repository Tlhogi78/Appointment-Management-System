package dao;

public class TestAppointment {

    public static void main(String[] args) {

        AppointmentDAO dao = new AppointmentDAO();

        boolean result = dao.addAppointment(
                "John Doe",
                "2026-10-10",
                "10:30:00",
                "Dr Smith",
                "General consultation"
        );

        if (result) {
            System.out.println("Appointment added successfully!");
        } else {
            System.out.println("Failed to add appointment.");
        }
        dao.viewAppointments();
    }
}
