package org.example.repository;

import org.example.model.Student;

import java.sql.*;

import java.util.ArrayList;
import java.util.List;

public class ProductRepository {
    public List<Student> findallstudents() throws Exception{
        List<Student> Allstudents = new ArrayList<>();
        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/jsonstudents",
                "root",
                "root");
        Statement statement=con.createStatement();
        ResultSet resultSet = statement.executeQuery("select*from StudentsDetails");
        while (resultSet.next()){
            int id = resultSet.getInt(1);
            String name = resultSet.getString(2);
            String subject = resultSet.getString(3);

            Allstudents.add(new Student( id,name,subject));
        }

        return Allstudents;
    }
}
