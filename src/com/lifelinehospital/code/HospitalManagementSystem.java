package com.lifelinehospital.code;

import java.sql.*;
import java.util.Scanner;

public class HospitalManagementSystem {
    private static final String url = "jdbc:mysql://localhost:3306/hospital_management_system_db";
    private static final String username = "root";
    private static final String password = "Shubham#098";

    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        try {
            Class.forName("com.sql.cj.jdbc.Driver");
        }catch(ClassNotFoundException e){
            System.out.println(e.getMessage());
        }

        Scanner scanner = new Scanner(System.in);

        try {
            Connection connection = DriverManager.getConnection(url, username, password);
            Patient patient = new Patient(connection, scanner);
            Doctor doctor = new Doctor(connection);

            while(true){
                System.out.println("*** HOSPITAL MANAGEMENT SYSTEM ***");
                System.out.println("1. Add Patients");
                System.out.println("2. View Patients");
                System.out.println("3. View Doctors");
                System.out.println("4. Book Appointment");
                System.out.println("5. Exit");

                System.out.println("Enter your choice: ");
                int choice = scanner.nextInt();


                switch(choice){
                    case 1: {
                        patient.addPatient();
                        System.out.println();
                    } break;

                    case 2: {
                        patient.viewPatient();
                        System.out.println();
                    } break;

                    case 3: {
                        doctor.viewDoctors();
                        System.out.println();
                    } break;

                    case 4: {
                        bookAppointment(patient, doctor, connection, scanner);
                        System.out.println();
                    } break;

                    case 5: {
                        System.out.println("THANK YOU! FOR USING HOSPITAL MANAGEMENT SYSTEM!!");
                    } return;

                    default:System.out.println("Enter a valid choice!");
                }
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }

    public static void bookAppointment(Patient patient, Doctor doctor, Connection connection, Scanner scanner) throws SQLException {
        System.out.print("Enter Patient Id: ");
        int patientId = scanner.nextInt();

        System.out.print("Enter Doctor Id: ");
        int doctorId = scanner.nextInt();

        System.out.print("Appointment Date (yyyy-mm-dd): ");
        String appointmentDate = scanner.next();

        if(patient.getPatientByID(patientId) && doctor.getDoctorByID(doctorId)) {
            if(checkDoctorAvailability(connection, doctorId, appointmentDate)){
                String appointmentQuery = "INSERT INTO appointments(patient_id, doctor_id, appointment_date) VALUES (?,?,?)";
                PreparedStatement preparedStatement = connection.prepareStatement(appointmentQuery);
                preparedStatement.setInt(1, patientId);
                preparedStatement.setInt(2, doctorId);
                preparedStatement.setString(3, appointmentDate);


                int rowsAffected = preparedStatement.executeUpdate();
                if(rowsAffected > 0){
                    System.out.println("Appointment is booked!");
                } else {
                    System.out.println("Failed to book an appointment!");
                }

            } else {
                System.out.println("Doctor isn't available on this date!");
            }
        } else {
            System.out.println("Either Patient or Doctor does not exist!");
        }

    }

    private static boolean checkDoctorAvailability(Connection connection, int doctorId, String appointmentDate) throws SQLException {
        String checkQuery = "SELECT COUNT(*) FROM appointments WHERE doctor_id = ? AND appointment_date = ?";

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(checkQuery);
            preparedStatement.setInt(1, doctorId);
            preparedStatement.setString(2, appointmentDate);
            ResultSet resultSet = preparedStatement.executeQuery();

            if(resultSet.next()){
                int count = resultSet.getInt(1);
                if(count ==1) {
                    return false;
                } else {
                    return true;
                }
            }
        } catch(SQLException e){
            e.printStackTrace();
        }
        return false;
    }
}
