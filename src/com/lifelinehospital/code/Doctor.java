package com.lifelinehospital.code;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Doctor {
    private Connection connection;

    public Doctor (Connection connection){
        this.connection = connection;
    }

    public void viewDoctors(){
        String query = "SELECT * FROM doctors";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();

            System.out.println("Doctors: ");
            System.out.println("+------------+---------------------+-------------------+");
            System.out.println("| Doctor ID  |        Name         | Specialization    |");
            System.out.println("+------------+---------------------+-------------------+");

            while(resultSet.next()) {
                int doctorId = resultSet.getInt("id");
                String name = resultSet.getString("name");
                String specialization = resultSet.getString("specialization");

                System.out.printf("| %-10s | %-19s | %-17s |\n", doctorId, name, specialization);
                System.out.println("+------------+---------------------+-------------------+");
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
    }

    public boolean getDoctorByID(int id){
        String query = "SELECT * FROM doctors WHERE id = ?";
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



