class Z implements Runnable
{
    public void run()
    {   
        for(int i=1;i<5;i++)
        {
        System.out.println("HI");
        try {
            Thread.sleep(10);
        }
         catch (InterruptedException e)  
        {
            e.printStackTrace();
        }
        }
    }
}
class Y implements Runnable//runnable is functional interface.and did not have
{                           //a start method.
    public void run()
    {   
        for(int i=1;i<5;i++)
        {
        System.out.println("HELLO");
        try {
            Thread.sleep(10);
        }
         catch (InterruptedException e)  
        {
            e.printStackTrace();
        }
        }
    }
}

public class runnable {
    public static void main(String[] args) {
        Runnable obj=new Z();
        Runnable obj1=new Y();
        Thread t1=new Thread(obj);
        Thread t2=new Thread(obj1);
        t1.start();
        t2.start();
    }
    
}
