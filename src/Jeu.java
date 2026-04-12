import java.util.*;
public class Jeu {
    public static void main(String[] args) {
        Modele modele = new Modele();

        List<Joueur> joueurs = new ArrayList<>();
        joueurs.add(new Joueur(2,2,modele));
        joueurs.add(new Joueur(2,2,modele));

        Controleur c = new Controleur(modele, joueurs);

        new Vue(modele, joueurs, c);

        System.out.println("Jeu lancé !");
    }
}