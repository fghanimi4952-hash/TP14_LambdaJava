package tp14.lambda;

import java.util.*;
import java.util.function.*;

public class ReferencesMethodes {
    public static void main(String[] args) {
        Function<String, Integer> parser = Integer::parseInt;
        Consumer<String> printer = System.out::println;
        BiFunction<String, String, Boolean> comparateur = String::equalsIgnoreCase;
        Supplier<List<String>> listFactory = ArrayList::new;

        System.out.println("Parsing : " + parser.apply("123"));
        printer.accept("Via référence de méthode");
        System.out.println("Comparaison : " + comparateur.apply("hello", "HELLO"));

        List<String> liste = listFactory.get();
        liste.add("Élément ajouté");
        System.out.println("Liste : " + liste);
    }
}
