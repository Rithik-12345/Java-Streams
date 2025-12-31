import java.lang.*;
import java.util.*;
import java.util.function.Function;

public class Basic {
    public static void main(String args[]){
        Function<Integer,Integer> fun =  n -> n*n;
        System.out.println(fun.apply(5));
    }
}
