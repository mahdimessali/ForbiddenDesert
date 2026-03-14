public class Jeu {
    public static void main(String[] args) {
        Modele modele = new Modele();
        for (int i = 0; i < modele.longeur; i++) {
            for (int j = 0; j < modele.largeur; j++) {
                modele.infoCase(i,j);
            }
        }
        modele.quantiteSable();
    }
}
