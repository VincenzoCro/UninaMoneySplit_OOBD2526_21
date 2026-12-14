package boundaries;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public abstract class PannelloBase extends JPanel {

    private static final long serialVersionUID = 1L;

    public PannelloBase() {
        setBackground(TemaApp.SFONDO_APP);
    }

    public void mostraErrore(String titolo, String messaggio) {
        JOptionPane.showMessageDialog(this, messaggio, titolo, JOptionPane.ERROR_MESSAGE);
    }

    public void mostraInfo(String titolo, String messaggio) {
        JOptionPane.showMessageDialog(this, messaggio, titolo, JOptionPane.INFORMATION_MESSAGE);
    }
}