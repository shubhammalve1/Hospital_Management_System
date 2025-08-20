package com.lifelinehospital.code;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Patient {
    private Connection connection;
    private Scanner scanner;

    public Patient (Connection connection, Scanner scanner){
        this.connection = connection;
        this.scanner = scanner;
    }

    public void addPatient(){
        scanner.nextLine();
        System.out.print("Enter Patient Name: ");
        String name = scanner.next();

        scanner.nextLine();
        System.out.print("Patient Age: ");
        int age = scanner.nextInt();

        scanner.nextLine();
        System.out.print("Patient Gender: ");
        String gender = scanner.nextLine();

        try {

            String query = "INSERT INTO patients(name, age, gender) VALUES(?,?,?)";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, name);
            preparedStatement.setInt(2, age);
            preparedStatement.setString(3, gender);

            int rowsAffected = preparedStatement.executeUpdate();
            if(rowsAffected > 0){
                System.out.println("Patient added Successfully!");
            } else {
                System.out.println("Patient addition failed!");
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }

    public void viewPatient(){
        String query = "SELECT * FROM patients";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();

            System.out.println("Patients: ");
            System.out.println("+-------------+---------------------+-----+--------+");
            System.out.println("| Patient ID  |        name         | Age | Gender | ");
            System.out.println("+-------------+---------------------+-----+--------+");

            while(resultSet.next()) {
                int patientID = resultSet.getInt("id");
                String name = resultSet.getString("name");
                int age = resultSet.getInt("age");
                String gender = resultSet.getString("gender");

                System.out.printf("| %-11s | %-19s | %-3s | %-6s |\n", patientID, name, age, gender);
                System.out.println("+-------------+---------------------+-----+--------+");

            }

        } catch (SQLException e){
            e.printStackTrace();
        }
    }

    public boolean getPatientByID(int id){
        String query = "SELECT * FROM patients WHERE id = ?";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();

            if(resultSet.next()){
                return true;
            } else {
                return false;
            }
        } catch(SQLException e){
            System.out.println(e.getMessage());
        }

        return false;
    }
}


