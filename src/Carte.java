public class Carte {
    private int nbLignes;
    private int nbColonnes;

    public Carte(int nbLignes, int nbColonnes){
        this.nbLignes = nbLignes;
        this.nbColonnes = nbColonnes;
    }

    public int getNbLignes() {
        return this.nbLignes;
    }
    public int getNbColonnes() {
        return this.nbColonnes;
    }
}
