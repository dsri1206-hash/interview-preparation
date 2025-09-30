import java.util.ArrayList;
import java.util.Collection;

public class collectionarray
 {
    public static void main(String[] args) {
        Collection<Integer> num=new ArrayList<>();
        num.add(3);
        num.add(4);
        num.add(6);
        for(int n:num)
        System.out.println(n);
    }
}
