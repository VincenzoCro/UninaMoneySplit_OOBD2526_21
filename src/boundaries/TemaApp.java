package boundaries;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JPanel;

public final class TemaApp {
	private TemaApp() {} // Impedisce l'istanziazione

    public static final Color SFONDO_APP = new Color(244, 246, 249);
    public static final Color SFONDO_CARD = Color.WHITE;
    public static final Font FONT_TITOLO = new Font("SansSerif", Font.BOLD, 16);

    public static void stilaCard(JPanel panel) {
        panel.setBackground(SFONDO_CARD);
    }

    public static void stilaRiga(JPanel riga) {
        riga.setBackground(SFONDO_CARD);
        // ... bordo e padding modificabili
    }
}
