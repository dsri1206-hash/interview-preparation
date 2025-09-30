package old;

import A;

class A
{
    public void show()
    {
        System.out.println("in show");
    }
}
public class Anonymousinner {
    public static void main(String[] args) 
    {
        A obj=new A()
        {
            public void show()
            {
                System.out.println("IN SHOW");// we donot create a class for use one fuction 
            }// this class show functio run in a output. outputis IN SHOW.
        };
        obj.show();
    }
    
}
