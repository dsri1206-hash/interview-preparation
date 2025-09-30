
class Counter
{
    int count;
    public synchronized void increment()
    {
        count++;
    }
}
public class Racecondition {
    public static void main(String[] args) throws InterruptedException {
        Counter c = new Counter();
        Runnable obj=()->{
            for(int i=1;i<=1000;i++)
            {
                c.increment();
            }
        };
         Runnable obj1=()->{
            for(int i=1;i<=1000;i++)
            {
                c.increment();
            }
        };
        Thread t1=new Thread(obj);
        Thread t2=new Thread(obj1);
        t1.start();
        t2.start();
        t1.join();//join method is allows your main thread to wait for the other 
        t2.join();//two thread to come back and join.
        System.out.println(c.count);
    }
}
