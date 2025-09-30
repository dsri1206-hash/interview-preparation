import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class student
{
    int age;
    String name;
    public student (int age,String name)
    {
    this.age=age;
    this.name=name;
    }
    @Override
    public String toString() {
        return "student [age=" + age + ", name=" + name + "]";
    }
    
}
public class comparator {
    public static void main(String[] args) {
        List<student> students=new ArrayList<>();
        students.add(new student(34,"sridhar"));
        students.add(new student(21, "vicky"));
        students.add(new student(25, "kishore"));
        Comparator<student>com=(s1,s2)->(s1.age>s2.age)?1:-1;
        Collections.sort(students,com);
        for(student s:students)
        {
            System.out.println(s);
        }


    }
    
}
