import javax.swing.*;
import java.awt.event.*;
import java.util.*;

public class Controleur implements KeyListener {

    private Modele modele;
    private List<Joueur> joueurs;
    private int joueurCourant = 0;
    private int actions = 4;

    public Controleur(Modele m, List<Joueur> j) {
        this.modele = m;
        this.joueurs = j;
    }

    private Joueur current() {
        return joueurs.get(joueurCourant);
    }

    @Override
    public void keyPressed(KeyEvent e) {

        if (actions <= 0) return;

        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP -> current().seDeplacer(Direction.haut);
            case KeyEvent.VK_DOWN -> current().seDeplacer(Direction.bas);
            case KeyEvent.VK_LEFT -> current().seDeplacer(Direction.gauche);
            case KeyEvent.VK_RIGHT -> current().seDeplacer(Direction.droite);

            case KeyEvent.VK_C -> current().creuser();
            case KeyEvent.VK_E -> current().explorer(joueurs);
            case KeyEvent.VK_R -> current().ramasserPiece();
        }

        actions--;

        if (actions == 0) finTour();
    }

    public void finTour() {

        actionsTempete();

        if (modele.estPerdu(joueurs)) {
            System.out.println("PERDU !");
            System.exit(0);
        }

        if (modele.estGagne(joueurs)) {
            System.out.println("GAGNÉ !");
            JOptionPane.showMessageDialog(null, "GAGNÉ !");
        }

        joueurCourant = (joueurCourant + 1) % joueurs.size();
        actions = 4;
    }

    private void actionsTempete() {
        Random r = new Random();

        int nbActions = (int) modele.getNiveauTempete();

        for (int i = 0; i < nbActions; i++) {

            int type = r.nextInt(3);

            if (type == 0) {
                modele.tempeteSouffle(Direction.values()[r.nextInt(4)], 1 + r.nextInt(3));
            }
            else if (type == 1) {
                modele.vagueChaleur(joueurs);
            }
            else {
                modele.tempeteAugmente();
            }
        }
    }

    public void keyReleased(KeyEvent e) {}
    public void keyTyped(KeyEvent e) {}

}