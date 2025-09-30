package old;
class Lap
{
    String name;
    int price;
    @Override
    public String toString() {
        return "Lap [name=" + name + ", price=" + price + "]";
    }
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((name == null) ? 0 : name.hashCode());
        result = prime * result + price;
        return result;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Lap other = (Lap) obj;
        if (name == null) {
            if (other.name != null)
                return false;
        } else if (!name.equals(other.name))
            return false;
        if (price != other.price)
            return false;
        return true;
    }
    
    
}
class Hashcode
{
    public static void main(String[] args)
     {
        Lap obj=new Lap();
        obj.name="hp";
        obj.price=20000;
        Lap obj1=new Lap();
        obj1.name="hp";
        obj1.price=20000;
        boolean result=obj.equals(obj1);//compare two objects
        System.out.println(result);
    }
}