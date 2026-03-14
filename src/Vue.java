import java.awt.*;
import javax.swing.*;
import java.util.Observable;
import java.util.Observer;

public class Vue extends JPanel implements Observer {
    public Vue() {}
    @Override
    public void update(Observable observable, Object o) {
        System.out.println("_________________");
    }
}
