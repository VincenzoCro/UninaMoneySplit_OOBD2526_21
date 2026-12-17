package boundaries;
import net.miginfocom.swing.MigLayout;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import controllers.ControllerGruppi;

import javax.swing.JLabel;
import javax.swing.JButton;

public class SchermataHome extends PannelloBase {

	private static final long serialVersionUID = 1L;
	
	private ControllerGruppi controllerGruppi;

	/**
	 * Create the panel.
	 */
	public SchermataHome(ControllerGruppi controllerGruppi) {
		this.controllerGruppi = controllerGruppi;
		
		setLayout(new MigLayout("", "[grow]", "[][grow]"));
		
		JPanel pannelloHeader = new JPanel();
		add(pannelloHeader, "cell 0 0,growx");
		pannelloHeader.setLayout(new MigLayout("", "[grow][][]", "[]"));
		
		JLabel lblTitoloApp = new JLabel("UninaMoneySplit");
		pannelloHeader.add(lblTitoloApp, "cell 0 0");
		
		JButton btnInviti = new JButton("Inviti");
		pannelloHeader.add(btnInviti, "cell 1 0");
		
		JButton btnProfilo = new JButton("Profilo");
		pannelloHeader.add(btnProfilo, "cell 2 0");
		
		JPanel pannelloCard = new JPanel();
		add(pannelloCard, "cell 0 1,alignx center,width 100:750:850,growy");
		pannelloCard.setLayout(new MigLayout("", "[grow][]", "[][grow]"));
		
		JLabel lblGruppi = new JLabel("Gruppi di cui fai parte");
		pannelloCard.add(lblGruppi, "cell 0 0");
		
		JButton btnCreaGruppo = new JButton("+ Crea Gruppo");
		pannelloCard.add(btnCreaGruppo, "cell 1 0");
		
		JScrollPane scrollPaneGruppi = new JScrollPane();
		pannelloCard.add(scrollPaneGruppi, "cell 0 1,span 2,grow");
		
		JPanel pannelloListaGruppi = new JPanel();
		scrollPaneGruppi.setViewportView(pannelloListaGruppi);
		pannelloListaGruppi.setLayout(new MigLayout("wrap 1, fillx, insets 0", "[grow, fill]", "[]"));
	}
}
