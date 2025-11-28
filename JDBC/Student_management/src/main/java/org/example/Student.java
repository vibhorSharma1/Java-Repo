package org.example;

public class Student {
       private int roll_number;
       private String name;
       private String father_name;
       private String Address;
       private int phone_number;
       private String e_mail;

    @Override
    public String toString() {
        return "student{" +
                "roll_number=" + roll_number +
                ", name='" + name + '\'' +
                ", father_name='" + father_name + '\'' +
                ", Address='" + Address + '\'' +
                ", phone_number=" + phone_number +
                ", e_mail='" + e_mail + '\'' +
                '}';
    }

    public int getRoll_number() {
        return roll_number;
    }

    public String getName() {
        return name;
    }

    public void setRoll_number(int roll_number) {
        this.roll_number = roll_number;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setFather_name(String father_name) {
        this.father_name = father_name;
    }

    public void setAddress(String address) {
        Address = address;
    }

    public void setPhone_number(int phone_number) {
        this.phone_number = phone_number;
    }

    public void setE_mail(String e_mail) {
        this.e_mail = e_mail;
    }

    public String getFather_name() {
        return father_name;
    }

    public String getAddress() {
        return Address;
    }

    public int getPhone_number() {
        return phone_number;
    }

    public String getE_mail() {
        return e_mail;
    }

    public Student(int roll_number, String name, String father_name, String address, int phone_number, String e_mail) {
        this.roll_number = roll_number;
        this.name = name;
        this.father_name = father_name;
        Address = address;
        this.phone_number = phone_number;
        this.e_mail = e_mail;
    }
    public Student(){

    }

}
