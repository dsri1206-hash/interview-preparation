enum Status
{
    Running,failed,pending,success;
}
public class Enum 
{
    public static void main(String[] args) 
    {
        Status[] ss=Status.values();//for print all the objects.
        for(Status s:ss)
        {
            System.out.println(s+":"+s.ordinal());//ordinal() keyword used for print values.
        }
    }
}
