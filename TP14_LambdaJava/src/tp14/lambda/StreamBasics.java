package tp14.lambda;

import java.util.*;
import java.util.stream.Collectors;

public class StreamBasics {
    public static void main(String[] args) {
        List<String> noms = Arrays.asList("Jean", "Pierre", "Marie", "Sophie", "Paul");

        List<String> nomsP = noms.stream()
                                 .filter(nom -> nom.startsWith("P"))
                                 .collect(Collectors.toList());
        System.out.println("Noms commençant par P : " + nomsP);

        List<String> nomsMaj = noms.stream()
                                   .map(String::toUpperCase)
                                   .collect(Collectors.toList());
        System.out.println("Noms en majuscules : " + nomsMaj);

        long count = noms.stream()
                         .filter(nom -> nom.length() > 4)
                         .count();
        System.out.println("Noms avec +4 lettres : " + count);
    }
}
