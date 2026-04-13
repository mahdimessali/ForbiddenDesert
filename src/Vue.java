import javax.swing.*;
import java.awt.*;
import java.util.List;

public class Vue extends JFrame {

    private Modele modele;
    private List<Joueur> joueurs;
    private Controleur controleur;

    private static final int TAILLE = 5;
    private static final int CELL_SIZE = 80;

    public Vue(Modele modele, List<Joueur> joueurs, Controleur c) {
        this.modele = modele;
        this.joueurs = joueurs;
        this.controleur = c;

        setTitle("Désert Interdit");
        setLayout(new BorderLayout());

        // 🎮 clavier
        addKeyListener(controleur);
        setFocusable(true);
        requestFocusInWindow();

        // 🎨 panneau principal
        DessinPanel panel = new DessinPanel();
        panel.setPreferredSize(new Dimension(TAILLE * CELL_SIZE, TAILLE * CELL_SIZE));
        panel.setFocusable(true);
        panel.requestFocusInWindow();

        add(panel, BorderLayout.CENTER);

        // 🔘 bouton fin de tour
        JButton fin = new JButton("Fin de tour");
        fin.setFocusable(false); // IMPORTANT pour clavier
        fin.addActionListener(e -> {
            controleur.finTour();
            panel.repaint();
        });

        add(fin, BorderLayout.SOUTH);

        // 🔄 refresh auto
        modele.addListener(panel::repaint);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // ============================
    // 🎨 CLASSE DESSIN
    // ============================

    class DessinPanel extends JPanel {

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            // 🧠 HUD (actions restantes)
            g.setColor(Color.BLACK);
            g.drawString("Actions restantes : " + controleur.getActions(), 10, 15);

            for (int i = 0; i < TAILLE; i++) {
                for (int j = 0; j < TAILLE; j++) {

                    Case c = modele.getCase(i, j);

                    int x = j * CELL_SIZE;
                    int y = i * CELL_SIZE;

                    // 🎨 couleur de base
                    switch (c.getZone()) {
                        case oeil -> g.setColor(new Color(0, 150, 255));
                        case crash -> g.setColor(Color.DARK_GRAY);
                        case decollage -> g.setColor(Color.GREEN);
                        case oasis -> g.setColor(new Color(0, 200, 100));
                        case tunnel -> g.setColor(Color.GRAY);
                        default -> g.setColor(new Color(210, 180, 140));
                    }

                    g.fillRect(x, y, CELL_SIZE, CELL_SIZE);

                    // 🟤 sable
                    if (c.getSable() > 0) {
                        int alpha = Math.min(200, c.getSable() * 80);
                        g.setColor(new Color(139, 69, 19, alpha));
                        g.fillRect(x, y, CELL_SIZE, CELL_SIZE);

                        g.setColor(Color.BLACK);
                        g.drawString(String.valueOf(c.getSable()), x + 10, y + 20);
                    }

                    // 🟢 exploration
                    if (c.estExploree()) {
                        g.setColor(new Color(255, 255, 255, 80));
                        g.fillRect(x, y, CELL_SIZE, CELL_SIZE);

                        g.setColor(Color.BLACK);
                        g.drawString("E", x + 5, y + 15);
                    }

                    // ⬛ grille
                    g.setColor(Color.BLACK);
                    g.drawRect(x, y, CELL_SIZE, CELL_SIZE);

                   // joueurrs
                    for (Joueur p : joueurs) {

                        if (p.getX() == i && p.getY() == j) {

                            // joueur courant
                            if (p == controleur.current()) {
                                g.setColor(Color.RED);
                            } else {
                                g.setColor(Color.BLUE);
                            }

                            // dessin du joueur
                            g.fillOval(x + 25, y + 25, 30, 30);

                            // petit label
                            g.setColor(Color.BLACK);
                            g.drawString("J", x + 35, y + 55);
                        }
                    }

                    // 🔍 coordonnées (debug utile)
                    g.setColor(Color.BLACK);
                    g.drawString(i + "," + j, x + 50, y + 15);
                }
            }
        }

        @Override
        public Dimension getPreferredSize() {
            return new Dimension(TAILLE * CELL_SIZE, TAILLE * CELL_SIZE);
        }
    }
}