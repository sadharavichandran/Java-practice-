public class OddorEven{
    void oddoreven(int num){
        
            if(num%2==0){
            System.out.println("Even Number");      }
        else{
            System.out.println("Odd Number");
        }
         
    }
    public static void main(String... number){
       
       int num=0;
        try{
         num=Integer.parseInt(number[0]);}
         catch(Exception e){
            System.out.println(e);
            return;
        }       
        OddorEven obj=new OddorEven();
        obj.oddoreven(num);}
}