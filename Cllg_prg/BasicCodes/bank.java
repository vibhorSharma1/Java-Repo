 class bankAccount{
    String name;
    int accountNumber;
    double balance = 0;
    private String password ;
    String address;
    bankAccount(String name, int accountNumber,String address){
        this.name = name;
        this.accountNumber = accountNumber;
        this.address = address;
    }
    public void setPassword(String password){
        this.password = password;
    }
    public void withdrawMoney(double amount){
        if(amount > balance){
            System.out.println("Insufficient balance");
        }
        if((amount+"")=="\\d+"){
          this.balance -= amount;
          System.out.println("Withdrawal successful");
        }else{
            System.out.println("Invalid amount");
        }
    }
    public void depositeMoney(double amount){
        if((amount+"")=="\\d+"){
            this.balance += amount;
            System.out.println("Deposited money successfully");
        }else{
            System.out.println("Invalid amount");
        }
    }
    public void changeName(String name){
        if(name.equalsIgnoreCase("A-Za-z")){
            this.name = name;
            System.out.println("Name changed successfully");
        }else{
            System.out.println("Invalid name");
        }
    }
    public void getPassBook(){
        System.out.println("Your passbook is:");
        System.out.println("Name:"+this.name);
        System.out.println("Account Number:"+this.accountNumber);
    }
    public void accountDetails(){
        System.out.println("Name:"+this.name);
        System.out.println("Account Number:"+this.accountNumber);
        System.out.println("Balance:"+this.balance);
        System.out.println("Address:"+this.address);
    }
}
public class bank {
   public static void main(String[] args) {
    bankAccount  account1 = new bankAccount("Mittal",1234,"Bangalore");
    account1.accountDetails();
   }
}