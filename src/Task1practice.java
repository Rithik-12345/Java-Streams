import java.lang.*;
import java.util.*;
import java.util.function.Predicate;

public class Task1practice{
    public static void main(String args[]){
        List<String> li = Arrays.asList("John","Alexandra","Ben","David","Christina","Amy");
        Predicate<String> pred = new Predicate<String>() {
            @Override
            public boolean test(String s) {
                return s.length()>=5;
            }
        };
        li.stream().filter(pred).forEach(System.out::println);
    }
}
