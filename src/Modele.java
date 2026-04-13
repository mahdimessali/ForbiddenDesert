import java.util.*;

public class Modele extends Observable {

    protected final int longeur = 5, largeur = 5;
    private Case[][] terrain;
    private float niveauTempete = 2;
    private List<Runnable> listeners = new ArrayList<>();


    public Modele() {
        terrain = new Case[longeur][largeur];

        for (int i = 0; i < longeur; i++) {
            for (int j = 0; j < largeur; j++) {
                terrain[i][j] = new Case(i, j, Zone.neutre);
            }
        }

        // TUNNELS
        terrain[1][2].setZone(Zone.tunnel);
        terrain[4][4].setZone(Zone.tunnel);

        //decollage
        terrain[0][0].setZone(Zone.decollage);

        // ŒIL
        terrain[2][2] = new Case(2, 2, Zone.oeil);

        // sable initial
        int[][] positions = {
                {0,2}, {1,1}, {1,3}, {2,0}, {2,4},
                {3,1}, {3,3}, {4,2}
        };

        for (int[] p : positions) {
            terrain[p[0]][p[1]].ajouteSable();
        }

        // pièces
        terrain[0][0].setPiece(Piece.MOTEUR);
        terrain[0][4].setPiece(Piece.HELICE);
        terrain[4][0].setPiece(Piece.GOUVERNAIL);
        terrain[4][4].setPiece(Piece.CAPTEUR);
        terrain[2][3].setZone(Zone.oasis);
    }

    // ---------------- ACCÈS ----------------

    public Case getCase(int i, int j) {
        return terrain[i][j];
    }

    public boolean estValide(int x, int y) {
        return x >= 0 && x < longeur && y >= 0 && y < largeur;
    }

    // ---------------- SABLE ----------------

    public int getSableTotal() {
        int total = 0;

        for (int i = 0; i < longeur; i++) {
            for (int j = 0; j < largeur; j++) {
                total += terrain[i][j].getSable();
            }
        }
        return total;
    }

    public void enleverSable(int x, int y) {
        terrain[x][y].retireSable();
    }

    public void ajouterSable(int x, int y) {
        terrain[x][y].ajouteSable();
    }

    // ---------------- TUNNELS ----------------

    public List<Case> getTunnels() {
        List<Case> tunnels = new ArrayList<>();

        for (int i = 0; i < longeur; i++) {
            for (int j = 0; j < largeur; j++) {
                if (terrain[i][j].getZone() == Zone.tunnel) {
                    tunnels.add(terrain[i][j]);
                }
            }
        }
        return tunnels;
    }

    // ---------------- TEMPÊTE ----------------

    public int[] getPositionOeil() {
        for (int i = 0; i < longeur; i++) {
            for (int j = 0; j < largeur; j++) {
                if (terrain[i][j].getZone() == Zone.oeil) {
                    return new int[]{i, j};
                }
            }
        }
        return null;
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

            cible.ajouteSable();

            terrain[x][y].setZone(Zone.neutre);
            cible.setZone(Zone.oeil);

            x = nx;
            y = ny;
        }
    }

    public void tempeteAugmente() {
        niveauTempete += 0.5;
    }

    public void vagueChaleur(List<Joueur> joueurs) {
        for (Joueur j : joueurs) {
            j.perdreEau(1);
        }
    }
    public double getNiveauTempete() {
        return niveauTempete;
    }

    // ---------------- FIN ----------------

    public boolean estPerdu(List<Joueur> joueurs) {
        if (getSableTotal() > 43) return true;
        if (niveauTempete >= 7) return true;

        for (Joueur j : joueurs) {
            if (j.estMort()) return true;
        }
        return false;
    }

    public boolean estGagne(List<Joueur> joueurs) {

        Set<Piece> pieces = new HashSet<>();

        for (Joueur j : joueurs) {
            pieces.addAll(j.getInventaire());
        }

        if (pieces.size() != 4) return false;

        for (Joueur j : joueurs) {
            Case c = getCase(j.getX(), j.getY());

            if (c.getZone() != Zone.decollage || c.getSable() > 0) {
                return false;
            }
        }

        return true;
    }

    // ---------------- LISTENERS ----------------


    public void addListener(Runnable r) {
        listeners.add(r);
    }

    public void notifyChange() {
        for (Runnable r : listeners) r.run();
    }
}