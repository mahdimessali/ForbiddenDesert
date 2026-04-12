import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.awt.image.BufferedImage;

public class Vue extends JFrame {

    private final Modele modele;
    private final List<Joueur> joueurs;
    private final Controleur controleur;

    private final int cellSize = 60;

    public Vue(Modele modele, List<Joueur> joueurs, Controleur c) {
        this.modele = modele;
        this.joueurs = joueurs;
        this.controleur = c;

        setTitle("Désert Interdit");
        setSize(650, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel grille = new JPanel(new GridLayout(5, 5));

        // =========================
        // CONSTRUCTION GRILLE
        // =========================
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {

                JButton b = new JButton();

                Case cse = modele.getCase(i, j);

                ImageIcon icon;

                // --- terrain ---
                if (cse.getZone() == Zone.oeil) {
                    icon = load("eye.jpeg");
                } else if (cse.getZone() == Zone.oasis) {
                    icon = load("oasis.jpeg");
                } else if (cse.getZone() == Zone.decollage) {
                    icon = load("rocket.jpeg");
                } else {
                    icon = load("sand.jpg");
                }

                // --- joueur prioritaire ---
                boolean joueurPresent = false;

                for (Joueur p : joueurs) {
                    if (p.getX() == i && p.getY() == j) {
                        joueurPresent = true;
                        break;
                    }
                }

                if (joueurPresent) {
                    icon = load("player.jpeg");
                }

                b.setIcon(icon);
                b.setBorderPainted(false);
                b.setFocusPainted(false);

                grille.add(b);
            }
        }

        JButton fin = new JButton("Fin de tour");
        fin.addActionListener(e -> controleur.finTour());

        add(grille, BorderLayout.CENTER);
        add(fin, BorderLayout.SOUTH);

        addKeyListener(controleur);
        setFocusable(true);
        requestFocusInWindow();

        setVisible(true);
    }

    // =========================
    // CHARGEMENT IMAGE (comme GamePanel)
    // =========================
    private ImageIcon load(String name) {
        // On cherche à la racine du classpath
        java.net.URL url = getClass().getClassLoader().getResource("images/" + name);

        if (url == null) {
            System.err.println("❌ Image introuvable : " + name);
            // Image de remplacement (carré gris par exemple)
            return new ImageIcon(createPlaceholder());
        }

        Image img = new ImageIcon(url)
                .getImage()
                .getScaledInstance(cellSize, cellSize, Image.SCALE_SMOOTH);

        return new ImageIcon(img);
    }

    // Image de secours si une image manque
    private Image createPlaceholder() {
        Image placeholder = new BufferedImage(cellSize, cellSize, BufferedImage.TYPE_INT_RGB);
        Graphics g = placeholder.getGraphics();
        g.setColor(Color.GRAY);
        g.fillRect(0, 0, cellSize, cellSize);
        g.setColor(Color.WHITE);
        g.drawString("?", cellSize/2 - 5, cellSize/2 + 5);
        g.dispose();
        return placeholder;
    }
}