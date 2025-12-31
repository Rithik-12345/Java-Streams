import java.lang.*;
import java.util.*;
import java.util.stream.Collectors;

public class Sentence2 {
    public static void main(String args[]){
        String fruits[] = {"Apple","Banana","Avocado","Mango","Apricot"};
        Set<String> fav_fruits = Set.of("Mango","Papaya","Avocado");
        Set<String> se = Arrays.stream(fruits).collect(Collectors.toSet());

        Set<String> sr = fav_fruits.stream().filter(se::contains).collect(Collectors.toSet());
        System.out.println(sr);
    }
}
