package Constructor;
class Student{
    private String name ;
    private int age;
    Student(String name, int age){
        this.name = name;
        this.age = age;
    }
    Student(){
        this.name="Sherr";
        this.age=20;
    }
    Student(Student s){
        this.name = s.name;
        this.age = s.age;
    }
    public void ShowDetails(){
        System.out.println("Name: " + name + ", Age: " + age);
    }
}
public class Constructor {

    public static void main(String[] args) {
        Student s1 = new Student("John", 22);
        Student s2 = new Student();
        Student s3 = new Student(s1);
        s1.ShowDetails();
        s2.ShowDetails();   
        s3.ShowDetails();
    }
}
