package old;
enum Status
{
    Running,failed,pending,success;
}
public class Enumswitch
 {
    public static void main(String[] args)
     {
        Status s=Status.Running;
        switch (s) {
            case success:
                System.out.println("All Good");
                break;
            case failed:
                System.out.println("Try again");
                break;
              case pending:
                System.out.println("wait");
                break;  
               
            default:
                System.out.println("finished");
                break;
        }
    }
}
