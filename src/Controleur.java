import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Controleur implements ActionListener, KeyListener {
    private Modele modele;
    private Vue vue;
    public Controleur(Modele modele, Vue vue) {
        this.modele = modele;
        this.vue = vue;
        //vue.addKeyListener(this);
        //vue.setFocusable(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {}

    @Override
    public void keyReleased(KeyEvent e) {}
}
