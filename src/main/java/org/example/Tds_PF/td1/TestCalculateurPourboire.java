package org.example.Tds_PF.td1;
import org.example.Tds_PF.td1.CalculateurPourboireV1;
import org.example.Tds_PF.td1.CalculateurPourboireV2;

// ===== TEST DES DEUX VERSIONS =====
public class TestCalculateurPourboire {
    public static void main(String[] args) {
        // --- Version 1 (mutable) ---
        CalculateurPourboireV1 v1 = new CalculateurPourboireV1();
        v1.ajouterPersonne("Alice");
        v1.ajouterPersonne("Bob");
        System.out.println("V1 - noms : " + v1.noms());
        System.out.println("V1 - pourcentage : " + v1.pourcentage());

        // --- Version 2 (fonctionnelle) ---
        CalculateurPourboireV2.Etat etat = new CalculateurPourboireV2.Etat(List.of(), 0);
        etat = CalculateurPourboireV2.ajouterPersonne(etat, "Alice");
        etat = CalculateurPourboireV2.ajouterPersonne(etat, "Bob");
        System.out.println("V2 - noms : " + etat.noms());
        System.out.println("V2 - pourcentage : " + etat.pourcentage());
    }
}
