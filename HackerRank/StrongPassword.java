import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

import static java.util.stream.Collectors.filtering;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;
public  class  StrongPassword {
    public  int minimumNumber(int n, String password) {
        // Return the minimum number of characters to make the password strong
        int su=0;
        if( password.length()<6){
             su= 6-password.length();
        }
            int r=4;
            int l=0,u=0,nu=0,s=0;
            System.out.println(s);
            for(int i=0;i<password.length();i++){
                if(l<1){
                    if((password.charAt(i)+"").matches("[a-z]")){
                        l++;r--;
                        System.out.println("lowe");
                    }
                }
                if(u<1){
                  if((password.charAt(i)+"").matches("[A-Z]")){
                        u++;r--;
                        System.out.println("upper");
                    }  
                }
                if(nu<1){
                  if((password.charAt(i)+"").matches("[\\d]")){
                        nu++;r--;
                        System.out.println("number");
                    }  
                }
                if(s<1){
                   if((password.charAt(i)+"").matches("[-!@#$%^&*()+]")){
                        s++;r--;
                        System.out.println("string");
                    } 
                }
            }
            return Math.max(r,su);
        }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine().trim());

        String password = sc.nextLine();
        StrongPassword sp=new StrongPassword();
        int answer = sp.minimumNumber(7, "AUzs-nV");
        System.out.println(answer);
        
    }
}


