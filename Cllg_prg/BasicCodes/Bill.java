import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class Bill {
    static void Payment(Locale locale,int a){
        NumberFormat nf =NumberFormat.getCurrencyInstance(locale);
        System.out.println("Total Price: Rs.");
        System.out.println(nf.format(a));
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Locale locale= new Locale("hi", "IN");
        System.out.println("How many item?");
        byte n=sc.nextByte();
        double []price =new double [n];
        String []name =new String[n];
        int []quantity = new int [n];
        int sum=0;
        for(int i=0;i<n;i++){
            System.out.println("Enter the name of item: ");
           
            name[i]=sc.next();
            System.out.println("Enter the price of item: ");
            
            price[i]=sc.nextDouble();
            System.out.println("Enter the quantity of item: ");
           
            quantity[i]=sc.nextInt();
        }
        System.out.printf("%-5s %-10s  %-8s %-10s %-5s %-10s %n","S.No","Name","Price","Quantity","GST","Total Price");
        for(int i=0;i<n;i++){
            System.out.printf("%-5s %-10s  %-8s %-10s %-5s %-10s %n",i+1,name[i],"Rs. "+price[i],""+quantity[i],"5%","Rs."+(price[i]+price[i]*0.05*quantity[i])) ;
            sum+=(price[i]+price[i]*0.05*quantity[i]);
        }
        Payment(locale, sum);
        

    }
}
