//import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class set {
    public static void main(String[] args) {
        Set <Integer> num =new TreeSet<Integer>();
        num.add(3);
        num.add(23);
        num.add(56);
        num.add(42);
        Iterator<Integer>value=num.iterator();
        while (value.hasNext()) 
        {
            System.out.println(value.next());//or
        }
        // for(int n:num)
        // {
        //     System.out.println(n);
        // }




    }
    
}
