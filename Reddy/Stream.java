import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Stream {
    public static void main(String[] args) {
        int size=100;
        List<Integer>num=new ArrayList<>(size);
        Random ran=new Random();
        for(int i=1;i<=size;i++)
        {
           num.add(ran.nextInt(100));
        }
        long startseq=System.currentTimeMillis();
        int sum1=num.stream()
                    .map(i->i*2)
                    .mapToInt(i->i)
                    .sum();
        long endseq=System.currentTimeMillis();
        
        long startpara=System.currentTimeMillis();
        int sum2=num.parallelStream()
                    .map(i->i*2)
                    .mapToInt(i->i)
                    .sum();
         long endpara=System.currentTimeMillis();
         System.out.println(sum1+" "+sum2);  
         System.out.println("seq "+(startseq-endseq));
         System.out.println("para "+(startpara-endpara));         
    }
    
}
