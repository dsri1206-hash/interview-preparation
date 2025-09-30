package old;
class A
{
    int age;
    public void show()
    {
        System.out.println("in show");
    }
     class B //static class B
    {
        public void play()
        {
        System.out.println("in play");
    }
}
}
public class Innerclass {
    public static void main(String[] args)
     {
        A obj=new A();
        obj.show();
        A.B obj1=obj.new B();//for non static method in inner class
        //A.B obj1=new A.B();   for static method
        obj1.play();
    }
    
}
