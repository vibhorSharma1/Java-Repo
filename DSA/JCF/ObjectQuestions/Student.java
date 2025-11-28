package ObjectQuestions;

public class Student implements Comparable<Student> {
    String name;
    int age;

    Student(String name,int age){
        this.name=name;
        this.age=age;
    }

    @Override
    public int compareTo(Student o) {
        return this.age -o.age;
    }

    @Override
    public String toString() {
        // TODO Auto-generated method stub
        return "{name:"+this.name+",age:"+this.age+"}";
    }

}
