package Inheretance;

class Emp{
    int eid;
    String ename,city;
    void setEmp(int eid, String ename, String city){
        this.eid = eid;
        this.ename = ename;
        this.city = city;
    }
    void getEmp(){
        System.out.println("Employee ID: " + eid);
        System.out.println("Employee Name: " + ename);
        System.out.println("City: " + city);
    }

}
class Pay extends Emp{
    int pid;
    String pname;
    float sal;
    void setPay(int pid, String pname, float sal){
        
        this.pid = pid;
        this.pname = pname;
        this.sal = sal;
    }
    void getPay(){
        System.out.println("Pay ID: " + pid);
        System.out.println("Pay Name: " + pname);
        System.out.println("Salary: " + sal);
    }
}
public class Inheretence{
    public static void main(String[] args) {
        Pay p = new Pay();
        p.setEmp(101, "John Doe", "New York");
        p.setPay(201, "Monthly Salary", 5000.00f);
        p.getEmp();
        p.getPay();
    }
}
