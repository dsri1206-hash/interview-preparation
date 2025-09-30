import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
public class map {
    public static void main(String[] args) {
        Map <String,Integer> student=new HashMap<>();
        student.put("sridhar", 45);
        student.put("kishore", 54);
        student.put("vicky", 67);
        System.out.println(student.keySet());
        for(String name:student.keySet())
        {
            System.out.println(name+":"+student.get(name));
        }
    }
    
}
