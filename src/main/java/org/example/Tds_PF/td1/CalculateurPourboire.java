package org.example.Tds_PF.td1;         
import java.util.ArrayList;
import java.util.List;

// ===== VERSION 1 : impérative (mutable) =====
class CalculateurPourboireV1 {
    private List<String> noms = new ArrayList<>();
    private int pourcentage = 0;

    public void ajouterPersonne(String nom) {
        noms.add(nom);
        if (noms.size() > 5) {
            pourcentage = 20;
        } else if (noms.size() > 0) {
            pourcentage = 10;
        }
    }

    public List<String> noms() { return noms; }
    public int pourcentage() { return pourcentage; }
}

// ===== VERSION 2 : fonctionnelle (immuable) =====
class CalculateurPourboireV2 {

    // record = structure de données immuable
    public static record Etat(List<String> noms, int pourcentage) {}

    public static Etat ajouterPersonne(Etat etat, String nom) {
        List<String> nouveauxNoms = new ArrayList<>(etat.noms());
        nouveauxNoms.add(nom);

        int nouveauPourcentage = 0;
        if (nouveauxNoms.size() > 5) {
            nouveauPourcentage = 20;
        } else if (nouveauxNoms.size() > 0) {
            nouveauPourcentage = 10;
        }

        return new Etat(nouveauxNoms, nouveauPourcentage);
    }
}