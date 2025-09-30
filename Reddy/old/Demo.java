package old;
class A
{
   public void get(int a)
   {
    System.out.println("one "+ a);
   }
   public void get(Integer a)
   {
    System.out.println("second "+a);
   }

}
public class Demo 
{
 public static void main(String[] args) 
 {
  A obj=new A();
    obj.get(Integer.valueOf(20));
    //System.out.println();
  
 }   
}
