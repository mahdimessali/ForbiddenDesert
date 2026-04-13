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

    public Joueur current() {
        return joueurs.get(joueurCourant);
    }
    public int getActions() {return actions;}

    @Override
    public void keyPressed(KeyEvent e) {
        if (actions <= 0) return;

        boolean actionEffectuee = true;

        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP -> current().seDeplacer(Direction.haut);
            case KeyEvent.VK_DOWN -> current().seDeplacer(Direction.bas);
            case KeyEvent.VK_LEFT -> current().seDeplacer(Direction.gauche);
            case KeyEvent.VK_RIGHT -> current().seDeplacer(Direction.droite);
            case KeyEvent.VK_C ->  current().creuser();
            case KeyEvent.VK_E -> current().explorer(joueurs);
            case KeyEvent.VK_R -> current().ramasserPiece();
            default -> actionEffectuee = false;
        }

        if (actionEffectuee) {
            actions--;
            modele.notifyChange();

            if (actions == 0) finTour();
        }
    }

    public void finTour() {
        actionsTempete();

        if (modele.estPerdu(joueurs)) {
            JOptionPane.showMessageDialog(null, "PERDU !");
            System.exit(0);
        }

        if (modele.estGagne(joueurs)) {
            JOptionPane.showMessageDialog(null, "GAGNÉ !");
            System.exit(0);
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
            } else if (type == 1) {
                modele.vagueChaleur(joueurs);
            } else {
                modele.tempeteAugmente();
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}
}