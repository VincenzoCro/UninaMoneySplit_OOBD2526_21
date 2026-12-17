package boundaries;

import javax.swing.JPanel;

import net.miginfocom.swing.MigLayout;

import java.sql.Date;
import java.text.SimpleDateFormat;

import javax.swing.JLabel;

public class RigaGruppo extends JPanel {

	private static final long serialVersionUID = 1L;
	
	private Long idGruppo;

	/**
	 * Create the panel.
	 */
	public RigaGruppo(Long idGruppo, String nome, String descrizione, int numeroMembri, Date data) {
		
		if(idGruppo != null)
			this.idGruppo = idGruppo;
		
		setLayout(new MigLayout("insets 10", "[]15[grow]25[]", "[]8[]"));
		
		JLabel lblIcona = new JLabel("Immagine");
		add(lblIcona, "cell 0 0, spany 2");
		
		JLabel lblNomeGruppo = new JLabel(nome);
		add(lblNomeGruppo, "cell 1 0");
		
		JLabel lblDescrizione = new JLabel(descrizione);
		add(lblDescrizione, "cell 1 1");
		
		JLabel lblNumeroMembri = new JLabel("Membri: " + numeroMembri);
		add(lblNumeroMembri, "cell 2 1");
		
		JLabel lblDataCreazione = new JLabel(data != null ? new SimpleDateFormat("dd/MM/yyyy").format(data) : "--/--/----");
		add(lblDataCreazione, "cell 2 0");
	}
	
	public Long getIdGruppo() {
		return idGruppo;
	}

}
