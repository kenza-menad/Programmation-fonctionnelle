package org;

import java.util.*;
import java.util.function.Function;

public class WordScore {

    // Méthode score : nb de caractères différents de 'a'
    static int score(String word) {
        return word.replaceAll("a", "").length();
    }

    // Classe interne qui implémente Comparator<String>
    static class ScoreComparator implements Comparator<String> {
        @Override
        public int compare(String o1, String o2) {
            // tri décroissant (le plus grand score d'abord)
            return Integer.compare(score(o2), score(o1));
        }
    }

    // Méthode de tri par défaut
    static List<String> rankedWords(List<String> words) {
        words.sort(new ScoreComparator());
        return words;
    }

    // Variante avec comparateur paramétré
    static List<String> rankedWords(Comparator<String> comp, List<String> words) {
        words.sort(comp);
        return words;
    }

    // Score avec bonus si le mot contient 'c'
    static int scoreWithBonus(String word) {
        int base = score(word);
        return (word.contains("c")) ? base + 5 : base;
    }

    // Générateur de comparateur
    static Comparator<String> genComparator(Function<String, Integer> scoring) {
        return (o1, o2) -> Integer.compare(scoring.apply(o2), scoring.apply(o1));
    }

    // Programme principal
    public static void main(String[] args) {
        List<String> words = new ArrayList<>(Arrays.asList("ada", "haskell", "scala", "java", "rust"));

        // Tri standard
        System.out.println(rankedWords(new ArrayList<>(words)));

        // Avec scoreWithBonus : 3 façons
        System.out.println(rankedWords(genComparator((Function<String, Integer>) WordScore::scoreWithBonus), new ArrayList<>(words)));

        System.out.println(rankedWords(genComparator(w -> scoreWithBonus(w)), new ArrayList<>(words)));

        System.out.println(rankedWords(genComparator(WordScore::scoreWithBonus), new ArrayList<>(words)));
    }
}

