package TDs_MAPC.MAPC_TD2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
//initialiser connaitre la taille et tirer les cartes une par une 
/**
 * Représente un jeu de cartes standard (52 cartes).
 */
public class Deck {

    private final List<Card> cards;

    /**
     * Construit un jeu complet de 52 cartes.
     */
    public Deck() {
        cards = new ArrayList<>();
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                cards.add(Card.get(rank, suit));
            }
        }
    }

    /**
     * Constructeur par recopie (copie superficielle).
     * Comme Card est immuable, c'est suffisant.
     */
    public Deck(Deck other) {
        this.cards = new ArrayList<>(other.cards);
    }

    /**
     * Mélange le jeu de cartes.
     */
    public void shuffle() {
        Collections.shuffle(cards);
    }

    /**
     * Pioche la carte du dessus (et la retire du deck).
     * @return la carte piochée
     */
    public Card draw() {
        if (cards.isEmpty()) {
            throw new IllegalStateException("Le deck est vide !");
        }
        return cards.remove(cards.size() - 1);
    }

    /**
     * Nombre de cartes restantes.
     */
    public int size() {
        return cards.size();
    }

    /**
     * Retourne une vue non modifiable des cartes.
     */
    public List<Card> getCards() {
        return Collections.unmodifiableList(cards);
    }

    @Override
    public String toString() {
        return "Deck{" +
                "cards=" + cards +
                '}';
    }
}
