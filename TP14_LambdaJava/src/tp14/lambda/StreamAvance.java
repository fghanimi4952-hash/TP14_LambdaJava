package tp14.lambda;

import java.util.*;
import java.util.stream.Collectors;

class Personne {
    private String nom;
    private int age;
    private String ville;

    public Personne(String nom, int age, String ville) {
        this.nom = nom; this.age = age; this.ville = ville;
    }

    public String getNom() { return nom; }
    public int getAge() { return age; }
    public String getVille() { return ville; }

    @Override
    public String toString() {
        return nom + " (" + age + ") - " + ville;
    }
}

public class StreamAvance {
    public static void main(String[] args) {
        List<Personne> personnes = Arrays.asList(
            new Personne("Jean", 25, "Paris"),
            new Personne("Marie", 30, "Lyon"),
            new Personne("Pierre", 20, "Paris"),
            new Personne("Sophie", 35, "Lyon"),
            new Personne("Paul", 40, "Marseille")
        );

        Map<String, List<Personne>> parVille = personnes.stream()
                .collect(Collectors.groupingBy(Personne::getVille));
        System.out.println("Par ville : " + parVille);

        double ageMoyen = personnes.stream()
                .mapToInt(Personne::getAge)
                .average().orElse(0);
        System.out.println("Âge moyen : " + ageMoyen);
    }
}
