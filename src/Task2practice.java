import java.lang.*;
import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;

public class Task2practice {
    public static void main(String args[]){
        Integer arr[] = {3,6,5,8,5,10,7};
        Function<Integer,Integer> fun = new Function<Integer, Integer>() {
            @Override
            public Integer apply(Integer integer) {
                return integer*integer;
            }
        };
        Predicate<Integer> pred = new Predicate<Integer>() {
            @Override
            public boolean test(Integer integer) {
                return integer%2==0;
            }
        };
        Arrays.stream(arr).filter(pred).map(fun).forEach(System.out::println);
    }
}
