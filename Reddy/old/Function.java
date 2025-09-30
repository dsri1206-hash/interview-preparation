package old;
@FunctionalInterface //the lambda expresion only works in function interface
interface A
{
    int add(int i,int j); // in functional interface there is a only one function.
}

public class Function 
{
   public static void main(String[] args) 
   {
        // A obj=new A() {
        //    public int add(int i,int j)
        //     {
        //         return i+j;            Normally creating a object
        //     }
        // };
        //  int result=obj.add(2, 4);
        //  System.out.println(result);
        A obj=(i,j)-> i+j ;
       int result = obj.add(2, 4);   //Lambda functional interface 
       System.out.println(result);
   }  
}
