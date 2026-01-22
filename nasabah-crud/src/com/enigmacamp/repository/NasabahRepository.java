package com.enigmacamp.repository;

import com.enigmacamp.config.DBConnector;
import com.enigmacamp.entity.Nasabah;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NasabahRepository {
    public Nasabah create(Nasabah nasabah) {
        String sql = "INSERT INTO nasabah (fullName, phoneNumber, nik, birthDate) VALUES (?,?,?,?) RETURNING id";
        try (Connection connection = DBConnector.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

             preparedStatement.setString(1, nasabah.getFullName());
             preparedStatement.setString(2, nasabah.getPhoneNumber());
             preparedStatement.setString(3, nasabah.getNik());
             preparedStatement.setDate(4, Date.valueOf(nasabah.getBirthDate()));

            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                nasabah.setId(resultSet.getInt("id"));
                System.out.println("A new nasabah was inserted successfully with id: " +  nasabah.getId());
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return nasabah;
    }

    public List<Nasabah> list() {
        List<Nasabah> nasabahList = new ArrayList<>();
        String sql = "SELECT * FROM nasabah";

        try (Connection connection = DBConnector.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String fullName = resultSet.getString("fullName");
                String phoneNumber = resultSet.getString("phoneNumber");
                String nik = resultSet.getString("nik");
                String birthDate = resultSet.getString("birthDate");

                Nasabah nasabah = new Nasabah(id, fullName, phoneNumber, nik, birthDate);

                nasabahList.add(nasabah);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return nasabahList;
    }

    public Nasabah updateNasabah(Nasabah nasabah) throws Exception {

        String sql = "UPDATE nasabah SET fullName=?, phoneNumber=?, nik=?, birthDate=? WHERE id=?";

        try(Connection connection = DBConnector.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setString(1, nasabah.getFullName());
            preparedStatement.setString(2, nasabah.getPhoneNumber());
            preparedStatement.setString(3, nasabah.getNik());
            preparedStatement.setDate(4, Date.valueOf(nasabah.getBirthDate()));
            preparedStatement.setInt(5, nasabah.getId());

            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                nasabah.setId(resultSet.getInt("id"));
                System.out.println("Nasabah updated Successfully");
                return nasabah;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return nasabah;
    }

    public void deleteNasabah(int id) throws Exception {
        String sql = "DELETE FROM nasabah WHERE id=?";

        try(Connection connection = DBConnector.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, id);
            int rowsDeleted = preparedStatement.executeUpdate();
            if (rowsDeleted>0) {
                System.out.println("Nasabah with ID " + id + "deleted Successfully");

            }else{
                throw new Exception("Delete Nasabah failed. not found");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw new Exception("Datasabase error");
        }
    }

    public Nasabah getByID(int id) throws Exception {
        Nasabah nasabah = new Nasabah();
        String sql = "SELECT * FROM nasabah WHERE id=?";

        try (Connection connection = DBConnector.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery()
        ) {
            preparedStatement.setInt(1, id);
            while (resultSet.next()) {

                String fullName = resultSet.getString("fullName");
                String phoneNumber = resultSet.getString("phoneNumber");
                String nik = resultSet.getString("nik");
                String birthDate = resultSet.getString("birthDate");

                nasabah = new Nasabah(id, fullName, phoneNumber, nik, birthDate);

                return nasabah;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw new Exception("Datasabase error");
        }
        return nasabah;
    }
}
