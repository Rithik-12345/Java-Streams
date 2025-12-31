import java.lang.*;
import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;

public class Stream1 {
    public static void main(String args[]){
        Function<Integer, Integer> fun = new Function<Integer, Integer>() {
            @Override
            public Integer apply(Integer integer) {
                return integer*integer;
            }
        };
        List<Integer> li = Arrays.asList(1,4,3,8,6,4,7);
        Predicate<Integer> pred = new Predicate<Integer>() {
            @Override
            public boolean test(Integer integer) {
                return integer%2==0;
            }
        };
        li.stream().filter(pred).sorted().map(fun).forEach(System.out::println);
    }
}
