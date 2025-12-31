import java.lang.*;
import java.util.*;
import java.util.function.Predicate;

public class Main{
    public static void main(String args[]){
        List<Integer> li = Arrays.asList(1,4,3,8,6,4,7);
        Predicate<Integer> pred =  integer -> integer%2==0;
        li.stream().filter(pred).sorted(Comparator.reverseOrder()).forEach(System.out::println);
        //System.out.println(count);
    }
}