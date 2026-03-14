import java.util.Observable;

public class Modele extends Observable {
    protected final int longeur = 5, largeur = 5;
    private Case[][] terrain;

    public Modele() {
        this.terrain = new Case[longeur][largeur];
        for (int i = 0; i < longeur; i++) {
            for (int j = 0; j < largeur; j++) {
                terrain[i][j] = new Case(i,j,Zone.neutre);
            }
        }
    }
    public Case getCase(int i, int j) {return terrain[i][j];}

    public void infoCase(int i, int j) { System.out.println(getCase(i,j));}

    public void quantiteSable() {
        System.out.print("La quantité de sable pour chaque case est de : ");
        for (int i = 0; i < longeur; i++) {
            System.out.println(" ");
            for (int j = 0; j <largeur ; j++) {
                System.out.print(" | " + terrain[i][j].getSable() + " ");
            }
        }
    }


}
