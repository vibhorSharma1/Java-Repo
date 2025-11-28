package org.example;

import java.util.ArrayList;
import java.util.List;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Student s1=new Student(1,"Dhruv","Mr Neeraj kumar sharma","C-9/12 Umesh park",74520102,"dhruvpandit132@gmail.com");
        Student s2=new Student(2,"Vibhor","Mr Neeraj kumar sharma","C-9/12 Umesh park",74520102,"dhruvpandit132@gmail.com");
        Student s3=new Student(3,"Amam","i don't know","apne ghr m",74520102,"sherrrrr132@gmail.com");

        //Adding Students
        Services.addStudent(s1);
        Services.addStudent(s2);
        Services.addStudent(s3);

        //Fetching Data by Roll Number
        Student student=Services.getStudentByRollNumber(1);
        System.out.println(student);

        //Update the Student
        student.setName("Cheta he kha de");
        student.setFather_name("Sherrrr");
        Services.updateStudent(student);

        //Print all student
        List<Student> allStudents=Services.getAllStudents();
        System.out.println(allStudents);

        //Delete Student


    }
}
