package TDs_MAPC.MAPC_TD2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Représente un ensemble de plusieurs jeux de cartes.
 */
public class MultiDeck {
//des fois il nous dis que'est ce qu'il manque  dans le construction donc il faut rajouter assert (c'est l'insertion)
    private final List<Deck> decks;

    /**
     * Construit un MultiDeck vide.
     */
    public MultiDeck() {
        this.decks = new ArrayList<>();
    }

    /**
     * Construit un MultiDeck à partir d'une liste de Decks.
     */
    public MultiDeck(List<Deck> decks) {
        this.decks = new ArrayList<>(decks);
    }


    public MultiDeck(int nbDecks){

        assert nbDecks > 0;
        this.decks = new ArrayList<>();
        for(int i=0; i<nbDecks; i++){
            this.decks.add(new Deck());
        }
    }

    /**
     * Constructeur par recopie (copie superficielle).
     */
    public MultiDeck(MultiDeck other) {
       //pas bien
       // this.decks = new ArrayList<>(other.decks);
        //mieux 
        this.decks = new ArrayList<>();
        for (Deck d : other.decks) {    
         this.decks.add(d); // Copie chaque deck
        }   
    }


    /**
     * Constructeur par recopie (copie profonde).
     */
    public MultiDeck(MultiDeck other, boolean deepCopy) {
        if (deepCopy) {
            this.decks = new ArrayList<>();
            for (Deck d : other.decks) {
                this.decks.add(new Deck(d)); // Copie chaque deck
            }
        } else {
            this.decks = new ArrayList<>(other.decks);
        }
    }

    /**
     * Ajoute un deck au MultiDeck.
     */
    public void addDeck(Deck deck) {
        decks.add(deck);
    }

    /**
     * Retourne une vue non modifiable de la liste des decks.
     */
    public List<Deck> getDecks() {
        return Collections.unmodifiableList(decks);
    }

    /**
     * Nombre de decks.
     */
    //public int size() {
    //  return decks.size();
    //}
    //le mieux est 
    public int size(){
        return decks.stream().mapToInt(Deck::size).sum();
    }
    
    public List<Card>cards(){
        return decks.stream().flatMap(d->d.getCards().stream()).toList();
    }

// tirer des cartes(essaie de faire ca sans API stream)
public Card draw(){
    assert size() >0;
return  decks.stream().filter(d->d.size()>0).findFirst().get().draw) }    /**
     * Nombre total de cartes dans le MultiDeck.
     */
    public int totalCards() {
        return decks.stream().mapToInt(Deck::size).sum();
    }

    @Override
    public String toString() {
        return "MultiDeck{" +
                "decks=" + decks +
                '}';
    }
}
