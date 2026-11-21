package boundaries;

import javax.swing.JOptionPane;
import javax.swing.JPanel;

public abstract class PannelloBase extends JPanel {

	public void mostraErrore(String titolo, String messaggio) {
		JOptionPane.showMessageDialog(this, messaggio, titolo, JOptionPane.ERROR_MESSAGE);
	}

	public void mostraInfo(String titolo, String messaggio) {
		JOptionPane.showMessageDialog(this, messaggio, titolo, JOptionPane.INFORMATION_MESSAGE);
	}
}
