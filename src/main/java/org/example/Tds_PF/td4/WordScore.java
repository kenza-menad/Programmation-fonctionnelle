package org.example.Tds_PF.td4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Comparator;
import java.util.function.Function;
import java.util.stream.Collectors;

public class WordScore {
    //score d'un mot : nb caractères !=a
    static int score (String word){
        return word.replaceAll("a","").length();
    }
    //tri d'une liste de mots par score descendant
     static Comparator<String> scoreComparator =
     (String o1, String o2) -> Integer.compare(score(o2), score(o1));

     static List<String> rankedWords(Comparator<String> comp, List<String> words) {
           List<String> rankedWords = new ArrayList<>(words);
           rankedWords.sort(comp);
           return rankedWords;}

    // Word score v2:score de base d'un mot : nnb caractères !=a
    //static Comparator<String> scoreWithBonusComparator =    (o1, o2) -> Integer.compare(scoreWithBonus(o2), scoreWithBonus(o1));
    static int score5(String word){
       int base=score(word);
       return (word.contains("c")) ? base+5:base;
    }
    //word score v3: -7 si le mot contient un s :
    static int scoremot (String word){
        return word.length();
    }
    //ou le faire avec une focntion objet:
    static Function<String, Integer>scoremot=
            w->w.length();
    
    static Function<String,Integer> penality=
        w->(w.contains("s")?-7:0);

    static Function<String,Integer> bonus=
        w->(w.contains("a")?5:0);

    //word score v4: le score de chaque mot de la liste:map
    static List<Integer>scorechaquemot(Function<String,Integer>scoremot,List<String>words){
        List<Integer>scoreliste=new ArrayList<>();
        for(String word:words){
            scoreliste.add(scoremot.apply(word));
        
        }return scoreliste;
    }
    static List<Integer> scorechaquemotv2(Function<String,Integer> scoremot,List<String>words){
        return words.stream().map(scoremot).collect(Collectors.toList());
    } 
    //Exrcice:
      //utiliser map pour réaliser les fonctions suivantes sur leséléments d’une liste
      //longueurs (“scala” donne 5)
      
      
      

      static List<Integer>longueur(Function<String,Integer>scoremot,List<String>words){
        List<Integer>longueurmot=new ArrayList<>();
    for(String word:words){
        longueurmot.add(scoremot.apply(word));
        
    }return longueurmot;}
      //v2
      static List<Integer>longueurv2(Function<String,Integer>scoremot,List<String>words){
        return words.stream().map(scoremot).collect(Collectors.toList());
      }
    
    //nombre de lettres ‘s’ (“scala” donne 1)
    static List<Integer> lettreS(List<String> words) {
    List<Integer> nombreS = new ArrayList<>();

    for (String word : words) {
        int count = 0;
        for (char c : word.toCharArray()) {
            if (c == 's') {
                count++;
            }
        }
    }

    return nombreS;
}

    //v2
    static List<Integer>lettreSv2(List<String>words){
        return words.stream().map(w->(int)w.chars().filter(c->c=='s').count()).collect(Collectors.toList());
     }
        
    //inversion du signe (1 donne -1)
    static List<Integer>inversion(List<Integer>numbers){
List<Integer>numbersinverse=new ArrayList<>();
for(Integer number:numbers){
    numbersinverse.add(-number);
    
}return numbersinverse;
    }
    //V2
    static List<Integer>inversionv2(List<Integer>numbers){
        return numbers.stream().map(x->-x).collect(Collectors.toList());
    }
    //doublement (1 donne 2)
    static List<Integer>doublement(List<Integer>numbers){
        List<Integer>numbersdouble=new ArrayList<>();
        for(Integer number:numbers){
            numbersdouble.add(number*2);}
            return numbersdouble;
        }
    //v2
    static List<Integer>doublementv2(List<Integer>numbers){
        return numbers.stream().map(x->x*2).collect(Collectors.toList());
    }
    //wordScore v5:liste de mots dont le score est > 1aucun changement de fonction existanteidée
    //filter
    static List<String>motscoreplusgrandque1(List<String>words,Function<String,Integer>scoremot){
        List<String>scoremots=new ArrayList<>();
        for(String word:words){
            if(scoremot.apply(word)>1){
                scoremots.add(word);
                
            }        }return scoremots;
    }
    //v2
    static List<String>motscoreplusgrandque1v2(List<String>words,Function<String,Integer>scoremot){
        return words.stream().filter(w->scoremot.apply(w)>1).collect(Collectors.toList());}
    
    //Exrcice
    //utiliser filter pour réaliser les fonctions suivantes surles éléments d’une liste
    //taille < 5 (“scala” KO, “java” OK)
    static List<String>tailleinf5(Function <String,Integer> scoremot,List<String>words){
        List<String>taillemots=new ArrayList<>();
        for(String word:words){
            if(scoremot.apply(word)<5){
                taillemots.add(word);

                
            }
        }return taillemots;}
        //v2
        static List<String>taillemotv2(Function<String,Integer> scoremot,List<String>words){
            return words.stream().filter(w->scoremot.apply(w)<5).collect(Collectors.toList());
        }

    //plus d’un ‘l’ (“scala” KO, “haskell” OK
    static List<String> plusdunl(List<String> words){
    List<String> motplusdunl = new ArrayList<>();
    for(String word : words){
        int count = 0;
        for(char c : word.toCharArray()){
            if(c == 'l') count++;
        }
        if(count > 1){
            motplusdunl.add(word);
        }   
    }
    return motplusdunl; 
}

    //v2
    static List<String> pludunlv2(List<String> words) {
    return words.stream()
                .filter(w -> w.chars().filter(c -> c == 'l').count() > 1)
                .collect(Collectors.toList());
}

    //nombres pairsnombres > 4
    static List<Integer>nombresup4(List<Integer>numbers){
        List<Integer>nombressup4=new ArrayList<>();
        for(Integer number:numbers){
            if(number>4){
                nombressup4.add(number);
                
            }
        }return nombressup4;
    }
    //v2
    static List<Integer>nombressup4v2(List<Integer>numbers){
        return numbers.stream().filter(n->n>4).collect(Collectors.toList());
    }
    //word score v6: 
    //liste de mots dont le score est > n
    //aucun changement de fonction existante idée
    static List<String>scoren(Function<String,Integer>scoremot,List<String>words,int n){
        List<String>motscoren=new ArrayList<>();
        for(String word:words){
            if (scoremot(word)>n){
                motscoren.add(word);
                
            }

        }return motscoren;
    }
    //v2
    static List<String>scorenv2(Function<String,Integer>scoremot,List<String>words,int n){
        return words.stream().filter(w->scoremot.apply(w)>n).collect(Collectors.toList());
    }
    //Exercice:
    //réalisez les fonctions suivantes sur une liste
    //nombres > 4, puis > 1
    //nombres divisibles par 5, puis par 2
    //mots de taille < 4, puis < 7
    //mots contenant plus de deux ‘s’, puis un

public static void main(String[] args) {
    List<String> words = Arrays.asList("ada", "haskell", "scala", "java", "rust");
    List<Integer> numbers = Arrays.asList(1, -2, 3, -4, 5);
    System.out.println(rankedWords(scoreComparator, words));
    System.out.println(scoremot.apply("scala"));
    System.out.println(penality.apply("scala"));
    System.out.println(bonus.apply("scala"));
    System.out.println(scorechaquemot(scoremot,words));
    System.out.println(lettreS(words));
    System.out.println(lettreSv2(words));
    System.out.println(inversion(numbers));
    System.out.println(inversionv2(numbers));
    System.out.println(doublement(numbers));
    System.out.println(doublementv2(numbers));
    System.out.println(motscoreplusgrandque1(words,scoremot));
    System.out.println(motscoreplusgrandque1v2(words,scoremot));
    System.out.println(tailleinf5(scoremot,words));
    System.out.println(taillemotv2(scoremot,words));
    System.out.println(plusdunl(words));
   System.out.println(pludunlv2(words));

}}