import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Student implements Comparable<Student>
{
    int age;
    String name;
    public Student(int age,String name)
    {
        this.age=age;
        this.name=name;
    }
    public int compareTo(Student that)
    {
        if(this.age>this.age)
        return 1;
        else
        return -1;
    }
    @Override
    public String toString() {
        return "Student [age=" + age + ", name=" + name + "]";
    }
    

}
public class comparable {
    public static void main(String[] args) {
        List<Student>com=new ArrayList<>();
        com.add(new Student(26, "SRIDHARAN"));
        com.add(new Student(31, "BARATH"));
        com.add(new Student(29, "KISHORE"));
        Collections.sort(com);

        for(Student s:com)
        {
            System.out.println(s);
        }
    }
    
}
