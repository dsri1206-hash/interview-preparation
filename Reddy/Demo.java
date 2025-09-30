enum Laptop
{
  macbook(2000),xps(1800),normal(500);
    private int price;

    private Laptop(int price) {
        this.price = price;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
    
}
public class Demo
 {
    public static void main(String[] args)
     {
        Laptop[] l=Laptop.values();
         for(Laptop lap:l)
         {
            System.out.println(lap+":"+lap.getPrice());
         }
    }
}
