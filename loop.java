import java.util.*;
public class loop{
    void displayNumbers(int n){
        for(int i=1;i<=n;i++){
            checkEvenOdd(i);           
        }
    }
    void checkEvenOdd(int n){
        if(n%2==0){
            System.out.println(n+" Even Number");
        }
        else{
            System.out.println(n+" Odd Number");
        }
    }
  public   static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter a number:");
    int n=0;
    try{
     n=sc.nextInt();}
     catch (Exception e){
        System.out.println(e);
        return;

     }     
      loop obj=new loop();
    obj.displayNumbers(n);}
}