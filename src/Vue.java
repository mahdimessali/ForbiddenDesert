import javax.swing.*;
import java.awt.*;
import java.util.List;

public class Vue extends JFrame {
    public Vue(Modele modele, List<Joueur> joueurs, Controleur c) {
        setTitle("Désert Interdit");
        setSize(600, 600);
        setLayout(new BorderLayout());

        JPanel grille = new JPanel(new GridLayout(5,5));

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                JButton b = new JButton();
                Case cse = modele.getCase(i,j);

                String txt;
                if (cse.getZone() == Zone.oeil) txt = "Oeil";
                else if (cse.getZone() == Zone.oasis) txt = "Oasis";
                else if (cse.getZone() == Zone.decollage) txt = "decollage";
                else txt = "⬜";

                txt += " " + cse.getSable();

                for (Joueur p : joueurs) {
                    if (p.getX() == i && p.getY() == j) {
                        txt += " 🧑‍🚀 J"+i+";";
                    }
                }

                b.setText(txt);
                grille.add(b);
            }
        }

        JButton fin = new JButton("Fin de tour");
        fin.addActionListener(e -> c.finTour());

        add(grille, BorderLayout.CENTER);
        add(fin, BorderLayout.SOUTH);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
}
