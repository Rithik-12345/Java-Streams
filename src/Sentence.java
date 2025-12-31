import java.lang.*;
import java.util.*;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Sentence {
    public static void main(String args[]){
        String Sentence = "Our channel provides Amazing automation content for Java and Selenium learners and professionals";
        String str = Sentence.toLowerCase();
        String str1[] = str.split(" ");
        Function<String,Integer> fun = new Function<String, Integer>() {
            @Override
            public Integer apply(String s) {
                return s.length();
            }
        };
        Predicate<String> pred = new Predicate<String>() {
            @Override
            public boolean test(String string) {
               return string.charAt(0)=='a';
            }
        };
        Consumer<String> con = new Consumer<String>() {
            @Override
            public void accept(String word) {
                System.out.println(new StringBuilder(word).reverse().toString()+"-"+word.length());
            }
        };
        Arrays.stream(str1).sorted(Comparator.comparing(fun::apply)).filter(pred).forEach(con);
    }
}
