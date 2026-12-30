Appointment Management System

A Java-based web application developed to manage patient appointments. The system allows users to book appointments and view existing appointment records through a web interface.

Technologies Used

Java

JSP (JavaServer Pages)

Jakarta Servlets

JDBC

MySQL

Apache Tomcat

NetBeans IDE

Features

Book new patient appointments.

Capture patient name, appointment date and time, doctor name, and reason for the visit.

Store appointment records in a MySQL database.

View all booked appointments.

Process form submissions using HTTP POST requests.

Application Structure

Controller: Handles appointment form submissions through AddAppointmentServlet.

DAO: Manages database operations through AppointmentDAO.

Model: Contains the database connection class.

Web Pages: Provides the appointment registration form and appointment listing page.

Database

Database name: appointmentdb

Table name: appointments

Column

Description

id

Appointment ID

patient_name

Patient name

appointment_date

Appointment date

appointment_time

Appointment time

doctor_name

Doctor name

reason

Appointment reason

The application uses MySQL Connector/J to connect to MySQL.

Running the Project

Install JDK 25 or a compatible JDK.

Install Apache Tomcat compatible with the Jakarta Servlet API used by the project.

Install MySQL Server and MySQL Workbench.

Create the appointmentdb database and appointments table.

Configure your local MySQL username and password in DBConnection.java.

Open the project in NetBeans.

Ensure the MySQL Connector/J library is available.

Run the application using Apache Tomcat.

Purpose

This project demonstrates practical skills in Java web development, JSP, Jakarta Servlets, JDBC, MySQL database integration, and web application deployment.
