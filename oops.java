class person{
    private double balance;    
    public person(double balance){
        this.balance=balance;
    }
public double getBalance(){
        return balance;
    }
public void setBalance(double balance){
        this.balance=balance;
    }
}
public class oops {
    public static void main(String[] args) {
        person p1=new person(5000);
        System.out.println("Initial Balance: "+p1.getBalance());
        p1.setBalance(7500);
        System.out.println("Updated Balance: "+p1.getBalance());
    }
}