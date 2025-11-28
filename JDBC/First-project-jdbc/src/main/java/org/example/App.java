package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 * Hello world!
 *
 */
public class App 
{
    public static String Loader_Driver="com.mysql.cj.jdbc.Driver";
    public static String URL="jdbc:mysql://localhost:3306/studentdb";
    public static String User_Name="root";
    public static String Password="vibhor@sharma@4311";
    public static void main( String[] args ) {
        try {
            //Load the driver
            Class.forName(Loader_Driver);
            //Making the connection
            Connection connection=DriverManager.getConnection(URL,User_Name,Password);
            //Create Statement
            Statement statement = connection.createStatement();
            //create query
            String query="select * from students";
            //Execute query
            ResultSet resultSet = statement.executeQuery(query);
            while(resultSet.next()){
                int Id=resultSet.getInt("id");
                String Name=resultSet.getString("name");
                String Cource=resultSet.getString("cource");
                System.out.println("Id: "+Id +", Name: "+Name +", Cource: "+Cource);
            }
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
