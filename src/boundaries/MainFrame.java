package boundaries;

import javax.swing.JFrame;

public class MainFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private PannelloBase contentPane;

	/**
	 * Create the frame.
	 */
	public MainFrame() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
	}
	
	public void cambiaSchermata(PannelloBase nuovaSchermata) {
		setContentPane(nuovaSchermata);
		revalidate();
		repaint();
	}

}
