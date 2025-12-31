import java.lang.*;
import java.util.*;
import java.util.stream.Stream;

public class Evenstream {
    public static void main(String args[]){
        List<Integer> li = Arrays.asList(8,3,2,9);
        Stream<Integer> data = li.stream();
        data.filter(n->n%2==0)
                .forEach(System.out::println);
    }
}
