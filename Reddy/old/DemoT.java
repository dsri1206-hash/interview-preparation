class A extends Thread
{
    public void run()
    {   
        for(int i=1;i<100;i++)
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
class B extends Thread
{
     public void run()
    {    
        for(int i=1;i<100;i++)
        {
        System.out.println("HELLO");
        try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
           
            e.printStackTrace();
        }
        }
    }
} 
public class DemoT 
{
    public static void main(String[] args) {
        A obj=new A();
        B obj1=new B();
        obj.start();
        try {
            Thread.sleep(9);
        } catch (InterruptedException e) {
           
            e.printStackTrace();
        }
        obj1.start();
    }
}
