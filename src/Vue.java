import javax.swing.*;
import java.awt.*;
import java.util.List;

public class Vue extends JFrame {

    private Modele modele;
    private List<Joueur> joueurs;
    private Controleur c;

    private static final int TAILLE = 5;
    private static final int CELL_SIZE = 80;
    private int joueurCourant = 0;

    public Vue(Modele modele, List<Joueur> joueurs, Controleur c) {
        this.modele = modele;
        this.joueurs = joueurs;
        this.c = c;

        setTitle("Désert Interdit");

        setLayout(new BorderLayout(0, 0));

        addKeyListener(c);
        setFocusable(true);

        DessinPanel panel = new DessinPanel();
        panel.setPreferredSize(new Dimension(TAILLE * CELL_SIZE, TAILLE * CELL_SIZE));
        panel.setOpaque(true);

        add(panel, BorderLayout.CENTER);

        JButton fin = new JButton("Fin de tour");
        fin.addActionListener(e -> {
            c.finTour();
            panel.repaint();
        });

        add(fin, BorderLayout.SOUTH);

        modele.addListener(() -> panel.repaint());

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    class DessinPanel extends JPanel {

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            for (int i = 0; i < TAILLE; i++) {
                for (int j = 0; j < TAILLE; j++) {

                    Case cse = modele.getCase(i, j);

                    int x = j * CELL_SIZE;
                    int y = i * CELL_SIZE;

                    switch (cse.getZone()) {
                        case oeil -> g.setColor(new Color(0, 150, 255));
                        case crash -> g.setColor(Color.DARK_GRAY);
                        case decollage -> g.setColor(Color.GREEN);
                        case oasis -> g.setColor(new Color(0, 200, 100));
                        case pieceMachine -> g.setColor(Color.ORANGE);
                        case tunnel -> g.setColor(Color.GRAY);
                        default -> g.setColor(new Color(210, 180, 140));
                    }

                    g.fillRect(x, y, CELL_SIZE, CELL_SIZE);

                    if (cse.getSable() > 0) {
                        g.setColor(new Color(194, 178, 128, 120));
                        g.fillRect(x, y, CELL_SIZE, CELL_SIZE);
                    }

                    g.setColor(Color.BLACK);
                    g.drawRect(x, y, CELL_SIZE, CELL_SIZE);

                    for (Joueur p : joueurs) {
                        if (p.getX() == i && p.getY() == j) {
                            if (joueurs.indexOf(p) == joueurCourant) {
                                g.setColor(Color.RED);
                            } else {
                                g.setColor(Color.PINK);
                            }
                            g.fillOval(x + 25, y + 25, 30, 30);
                        }
                    }
                }
            }
        }

        @Override
        public Dimension getPreferredSize() {
            return new Dimension(TAILLE * CELL_SIZE, TAILLE * CELL_SIZE);
        }
    }
}