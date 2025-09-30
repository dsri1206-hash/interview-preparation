import java.util.ArrayList;

public class Table {
    public ArrayList<Integer> evennum(int n)
    {
        ArrayList<Integer>evennumbers=new ArrayList<>();


        for(int a = 1;a<=n;a++)
        {
            if(a % 2 == 0){
                evennumbers.add(a);
            }
           
        }
        return evennumbers;
    }
    public static void main(String[] args) {
        // int num=9;
        // if(num%2==0)
        // {
        //     System.out.println("even number "+ num);

        // }
        // else
        // {
        //     System.out.println("not a even number");
        // }
      ArrayList<Integer>evenNumbersList = new Table().evennum(10);
      System.out.println(evenNumbersList); 
      
    }
    
}
