<%@ page import="java.sql.Connection" %>
<%@ page import="java.sql.PreparedStatement" %>
<%@ page import="java.sql.ResultSet" %>
<%@ page import="model.DBConnection" %>

<!DOCTYPE html>
<html>
    <head>
        <title>Appointments</title>
    </head>
    <body>

        <h1>Booked Appointments</h1>

        <table border="1">
            <tr>
                <th>ID</th>
                <th>Patient Name</th>
                <th>Date</th>
                <th>Time</th>
                <th>Doctor</th>
                <th>Reason</th>
            </tr>

            <%
                String sql = "SELECT * FROM appointments";

                try (Connection connection = DBConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql); ResultSet resultSet = statement.executeQuery()) {

                    while (resultSet.next()) {
            %>

            <tr>
                <td><%= resultSet.getInt("id")%></td>
                <td><%= resultSet.getString("patient_name")%></td>
                <td><%= resultSet.getDate("appointment_date")%></td>
                <td><%= resultSet.getTime("appointment_time")%></td>
                <td><%= resultSet.getString("doctor_name")%></td>
                <td><%= resultSet.getString("reason")%></td>
            </tr>

            <%
                }

            } catch (Exception e) {
            %>

            <tr>
                <td colspan="6">Error: <%= e.getMessage()%></td>
            </tr>

            <%
                }
            %>

        </table>

    </body>
</html>
