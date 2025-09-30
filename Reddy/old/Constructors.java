package old;
class A extends java.lang.Object//default but cannot see that/
{
    A()
    {   super();
        System.out.println("in A");
    }
    A(int s)
    {   super();//defaultly created in all constructors
        System.out.println("In A this");
    }
}
class B extends A
{
    B()
    {
        super();// calls a() super.
        System.out.println("in B");
    }
    B(int f)
    {   this();//this method executive the constructors of the same class.
        System.out.println("In B this");
    }
}
public class Constructors 
{
    public static void main(String[] args)
     {
        B obj=new B(5);
        System.out.println(obj);//to remove a warning
    }
}
