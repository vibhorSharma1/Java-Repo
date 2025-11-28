package org.example.demo;

import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;

public class RbDemo {
    public static void main(String[] args)  {
        ResourceBundle rb;
        Locale locale;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the language: ");
        System.out.println("Press 1 for English");
        System.out.println("Press 2 for Hindi");
        System.out.println("Press 3 for Japanese");
        int lc=sc.nextInt();
        switch (lc) {
            case 1:
                locale=new Locale("en", "US");
                break;
            case 2:
                locale=new Locale("hi", "IN");
                break;
            case 3 :
                locale=new Locale("jp", "JP");
                break;
            default:
                locale=new Locale("en", "US");
                break;
        }
        rb=ResourceBundle.getBundle("ResourceBun", locale);
        System.out.println(rb.getString("GET_NAME"));

    }
}
//V:\Programs\JAVA\JDBC\Cllg\src\main\java\org\example\ResourceBun_en_US.properties