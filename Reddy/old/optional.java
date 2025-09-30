
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class optional {
    public static void main(String[] args) {
        List<String> names=Arrays.asList("sridhar","vicky","kishore");
       Optional< String> name=names.stream()
                        .filter(str->str.contains("r"))
                        .findFirst();
                       // .orElse("not found");
                       System.out.println(name.get());
    }
    
}
