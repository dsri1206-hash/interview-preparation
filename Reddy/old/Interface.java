
interface computer
{
    void code();
}
class Laptop implements computer
{
    public void code()
    {
        System.out.println("in code");
    }
}
class Desktop implements computer
{
    public void code()
    {
        System.out.println("IN CODE");
    }
}
class Developer 
{
    public void devel(computer com)
    {
        com.code();
    }
}
public class Interface
 {
    public static void main(String[] args)
     {
        computer lap=new Laptop();
        computer desk=new Desktop();    
        Developer deve=new Developer();
        deve.devel(lap);
    }
}
