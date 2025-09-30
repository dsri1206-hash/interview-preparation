import java.util.Arrays;

class Demo
{
    public int[] reverse(int a[])
    {
        int[] ReverseArray=new int[a.length];
        int y=0;
        for(int i=a.length-1;i>=0;i--)
        {
            
            ReverseArray[y++]=a[i];
            System.out.println(i);
        }
        return ReverseArray;
    }
}
public class Test {
    public static void main(String[] args) {
        int[] arr={4,7,5,2};

        Demo re=new Demo();
      int[] result=  re.reverse(arr);
      System.out.println(Arrays.toString(result));
    }
    
}
