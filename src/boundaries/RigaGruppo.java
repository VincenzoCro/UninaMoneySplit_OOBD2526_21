package boundaries;

import javax.swing.JPanel;

import net.miginfocom.swing.MigLayout;

import java.sql.Date;
import java.text.SimpleDateFormat;

import javax.swing.JLabel;

public class RigaGruppo extends JPanel {

	private static final long serialVersionUID = 1L;

	/**
	 * Create the panel.
	 */
	public RigaGruppo(Long idGruppo, String nome, String descrizione, int numeroMembri, Date data) {
		
		setLayout(new MigLayout("insets 10", "[]15[grow]25[]", "[]8[]"));
		
		JLabel lblIcona = new JLabel("Immagine");
		add(lblIcona, "cell 0 0, spany 2");
		
		JLabel lblNomeGruppo = new JLabel(nome);
		add(lblNomeGruppo, "cell 1 0, growx, wmin 0");
		
		JLabel lblDescrizione = new JLabel(descrizione);
		add(lblDescrizione, "cell 1 1, growx, wmin 0");
		
		JLabel lblNumeroMembri = new JLabel("Membri: " + numeroMembri);
		add(lblNumeroMembri, "cell 2 1,alignx right");
		
		JLabel lblDataCreazione = new JLabel(data != null ? new SimpleDateFormat("dd/MM/yyyy").format(data) : "--/--/----");
		add(lblDataCreazione, "cell 2 0,alignx right");
	}
}
