import java.util.*;
public class arraylist{
    public static void main(String args[]){
            ArrayList<Integer> list=new ArrayList<>();
            list.add(90);
            list.add(70);       
            list.add(80);
            list.add(30);  
            System.out.println("ArrayList elements: "+list);
            //highest marks
            int max=Collections.max(list);
            System.out.println("Highest marks: "+max);
            //lowest marks
            int min=Collections.min(list);      
            System.out.println("Lowest marks: "+min);
            //average marks
            int sum=0;  
            for(int i:list){
                sum+=i; 
        
            }
            double avg=sum/list.size();
            System.out.println("Average marks: "+avg);  
            //remove if mark below 40
            list.removeIf(i->i<40);
            //print updated list
            System.out.println("Updated ArrayList: "+list);

            //linked list
            LinkedList<Integer> list1=new LinkedList<>();
            list1.add(90);  
            list1.add(70);
            list1.addFirst(80);
            list1.addLast(30);  
            System.out.println("LinkedList elements: "+list1);
}}