
class A
{
    public void show() throws ClassNotFoundException //throws used in function 
    {
        Class.forName("Ducking");//main class name.
    }
}
public class Ducking
 {
    static{
        System.out.println("class loaded");//static block.
    }
    public static void main(String[] args)
     {
        A obj=new A();
        try {
            obj.show();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
