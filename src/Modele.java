import java.util.List;
import java.util.Observable;
import java.util.*;

public class Modele extends Observable {
    protected final int longeur = 5, largeur = 5;
    private Case[][] terrain;
    private int niveauTempete = 2;
    private int sableTotal = 0;

    public Modele() {
        terrain = new Case[longeur][largeur];

        for (int i = 0; i < longeur; i++) {
            for (int j = 0; j < largeur; j++) {
                terrain[i][j] = new Case(i, j, Zone.neutre);
            }
        }

        terrain[2][2] = new Case(2, 2, Zone.oeil);
        // l'initialisation du sable
        int[][] positions= {{0,2}, {1,1}, {1,3}, {2,0}, {2,4}, {3,1}, {3,3}, {4,2} };

        for(int[] pos : positions){
            terrain[pos[0]][pos[1]].ajouteSable();
            sableTotal++;
        }
        terrain[0][0].setPiece(Piece.MOTEUR);
        terrain[0][4].setPiece(Piece.HELICE);
        terrain[4][0].setPiece(Piece.GOUVERNAIL);
        terrain[4][4].setPiece(Piece.CAPTEUR);
    }

    public Case getCase(int i, int j) {
        return terrain[i][j];
    }

    public boolean estValide(int x, int y) {
        return x >= 0 && x < longeur && y >= 0 && y < largeur;
    }

    public void ajouterSable(int x, int y) {
        terrain[x][y].ajouteSable();
    }

    public int[] getPositionOeil() {
        for(int i =0; i< longeur; i++){
            for(int j=0; j< largeur; j++){
                if(terrain[i][j].getZone() == Zone.oeil){
                    return new int[]{i, j};
                }
            }
        }
        return null;
    }

    public void afficherSable() {
        for (int i = 0; i < longeur; i++) {
            for (int j = 0; j < largeur; j++) {
                System.out.print(terrain[i][j].getSable() + " ");
            }
            System.out.println();
        }
    }

    public void tempeteSouffle(Direction d, int force) {
        int[] pos = getPositionOeil();
        int x = pos[0];
        int y = pos[1];

        for (int i = 0; i < force; i++) {

            int nx = x;
            int ny = y;

            switch (d) {
                case haut -> nx--;
                case bas -> nx++;
                case gauche -> ny--;
                case droite -> ny++;
            }

            if (!estValide(nx, ny)) return;

            Case cible = terrain[nx][ny];

            if (cible.getSable() < 2) {
                cible.ajouteSable();
                sableTotal++;
            }

            // déplacement de l’œil
            terrain[x][y] = new Case(x, y, Zone.neutre);
            terrain[nx][ny] = new Case(nx, ny, Zone.oeil);

            x = nx;
            y = ny;
        }
    }
    public void vagueChaleur(List<Joueur> joueurs) {
        for (Joueur j : joueurs) {
            j.perdreEau(1);
        }
    }

    public void tempeteAugmente() {
        niveauTempete += 0.5;
    }

    public boolean estPerdu(List<Joueur> joueurs) {
        if (sableTotal > 43) return true;
        if (niveauTempete >= 7) return true;

        for (Joueur j : joueurs) {
            if (j.estMort()) return true;
        }
        return false;
    }

    public int getNiveauTempete() {
        return niveauTempete;
    }
    public boolean estGagne(List<Joueur> joueurs) {

        // vérifier que toutes les pièces sont récupérées
        Set<Piece> toutes = new HashSet<>();

        for (Joueur j : joueurs) {
            toutes.addAll(j.getInventaire());
        }

        if (toutes.size() != 4) return false;

        // vérifier position piste
        for (Joueur j : joueurs) {
            Case c = getCase(j.getX(), j.getY());

            if (c.getZone() != Zone.decollage || c.getSable() > 0)
                return false;
        }

        return true;
    }


}