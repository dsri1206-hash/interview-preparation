class pattern 
{
    public void one(int n)
    {
         for(int i=1;i<=n;i++)//i=row,j=coloum
    {
        for(int j=1;j<=i;j++)
        {
            System.out.print("* ");
        }
        System.out.println();
    }
    }
     public void two(int n)
    {
         for(int i=1;i<=n;i++)
    {
        for(int j=1;j<=n-i+1;j++)
        {
            System.out.print("* ");
        }
        System.out.println();
    }
    }
      public void three(int n)
    {
         for(int i=1;i<=n;i++)
    {
        for(int j=1;j<=i;j++)
        {
            System.out.print(j);
        }
        System.out.println();
    }
    }
       public void four(int n)
    {
         for(int i=1;i<=2*n-1;i++)
    {
        int t=(i>=n)?2*n-i:i;
        for(int j=1;j<=t;j++)
        {
            System.out.print("*");
        }
        System.out.println();
    }
    }
      public void five(int n)
    {
         for(int i=1;i<=2*n-1;i++)
    {
        int s=(i<=n)?(n-i):(i-n);
        for(int k=1;k<=s;k++)
        {
            System.out.print(" ");
        }
        int t=(i>=n)?2*n-i:i;
        for(int j=1;j<=t;j++)
        {
            System.out.print("* ");
        }
        System.out.println();
    }
    }
   
}
public class Stars {
    public static void main(String[] args) {
        pattern p=new pattern();
       // p.one(4);
       // p.two(5);
      // p.three(3);
      // p.four(4);
      p.five(4);
    }
    
}
