import java.util.*;

public class Joueur {
    private int x, y;
    private int eau = 5;
    private Modele modele;
    private List<Piece> inventaire = new ArrayList<>();
    private Role role = Role.NORMAL;

    public Joueur(int x, int y, Modele m) {
        this.x = x;
        this.y = y;
        this.modele = m;
    }

    public void seDeplacer(Direction d) {
        int nx = x, ny = y;

        switch (d) {
            case haut -> nx--;
            case bas -> nx++;
            case gauche -> ny--;
            case droite -> ny++;
        }

        if (modele.estValide(nx, ny) && !modele.getCase(nx, ny).estBloquee()) {
            x = nx;
            y = ny;
        }
    }



    public void explorer(List<Joueur> joueurs) {
        Case c = modele.getCase(x, y);
        c.explorer();

        if (c.getZone() == Zone.oasis && !c.estMirage()) {
            for (Joueur j : joueurs) {
                if (j.getX() == x && j.getY() == y) {
                    j.gagnerEau(2);
                }
            }
        }
    }
    public void gagnerEau(int q) {
        eau = Math.min(5, eau + q);
    }
    public void creuser() {
        Case c = modele.getCase(x, y);

        if (role == Role.ARCHEOLOGUE) {
            c.retireSable();
            c.retireSable();
        } else {
            c.retireSable();
        }
    }

    public void perdreEau(int q) {
        eau -= q;
        System.out.println("Eau restante : " + eau);
    }

    public boolean estMort() {
        return eau <= 0;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public List<Piece> getInventaire() {
        return inventaire;
    }
    public void ramasserPiece() {
        Case c = modele.getCase(x, y);

        if (c.aPiece()) {
            inventaire.add(c.getPiece());
            c.ramasserPiece();
            System.out.println("Pièce récupérée !");
        }
    }

}


