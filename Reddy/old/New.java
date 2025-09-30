package old;
class Human
{
    private int age;
    private String name;
    public int getage(int a)
    {
        age=a;
        return age;
    }
    // public void setage(int a)
    // {
    //     age=a;
    // }
    public String getname()
    {
        return name;
    }
    public void setname(String n)
    {
        name=n;
    }
}
class New
{
 public static void main(String[] args) {
    Human obj=new Human();
   int r= obj.getage(24);
    obj.setname("sridhar");
    
   System.out.println(r);
    System.out.println(obj.getname());
    
 }   
}