package org.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Services {
    public static void  addStudent(Student student){
        String sql="insert into student (roll_number,name,father_name,address,phone_number,e_mail) values(?,?,?,?,?,?)";
        try{
            Connection connection= org.example.connection.getConnection();
            PreparedStatement preparedStatement=connection.prepareStatement(sql);
            preparedStatement.setInt(1,student.getRoll_number());
            preparedStatement.setString(2,student.getName());
            preparedStatement.setString(3,student.getFather_name());
            preparedStatement.setString(4,student.getAddress());
            preparedStatement.setInt(5,student.getPhone_number());
            preparedStatement.setString(6,student.getE_mail());
            int update=preparedStatement.executeUpdate();
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
    public static Student getStudentByRollNumber(int roll){
        String sql="select * from student where roll_number=?";
        Student student=new Student();
        try {
            Connection connection = org.example.connection.getConnection();
            PreparedStatement preparedStatement =connection.prepareStatement(sql);
            preparedStatement.setInt(1,roll);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()){
                student.setRoll_number(resultSet.getInt("roll_number"));
                student.setName(resultSet.getString("name"));
                student.setFather_name(resultSet.getString("father_name"));
                student.setAddress(resultSet.getString("address"));
                student.setPhone_number(resultSet.getInt("phone_number"));
                student.setE_mail(resultSet.getString("e_mail"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return student;
    }
    public static void updateStudent(Student student){
        String sql="update student set name=?, father_name=?,address=?,phone_number=?,e_mail=? where roll_number=?";
        try{
            Connection connection = org.example.connection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1,student.getName());
            preparedStatement.setString(2,student.getFather_name());
            preparedStatement.setString(3,student.getAddress());
            preparedStatement.setInt(4,student.getPhone_number());
            preparedStatement.setString(5,student.getE_mail());
            preparedStatement.setInt(6,student.getRoll_number());
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    public static List<Student> getAllStudents() {
        String sql = "select * from student";
        List<Student> students=new ArrayList<>();
        try {
            Connection connection = org.example.connection.getConnection();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);
            while(resultSet.next()){
                Student student=new Student();
                student.setRoll_number(resultSet.getInt("roll_number"));
                student.setName(resultSet.getString("name"));
                student.setFather_name(resultSet.getString("father_name"));
                student.setAddress(resultSet.getString("address"));
                student.setPhone_number(resultSet.getInt("phone_number"));
                student.setE_mail(resultSet.getString("e_mail"));
                students.add(student);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return students;
    }
    public static void deleteStudent(int roll){
        String sql="delete * from student where roll_number=?";
        try{
            Connection connection = org.example.connection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1,roll);
            int update = preparedStatement.executeUpdate();
            System.out.println("Deleted Students are :"+update);
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
}
