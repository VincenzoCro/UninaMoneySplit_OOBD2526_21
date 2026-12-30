package entities;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public class Gruppo {

	private Long id;
	private String nome;
	private String percorsoImmagineGruppo;
	private String descrizione;
	private Date dataCreazione;
	
	private Profilo proprietario;
	private Set<Partecipazione> partecipazioni;   //Usare un Set garantisce unicità
	private List<Spesa> spese;
	
	public Gruppo(Long id, String nome, String descrizione) {
		this.id = id;
		this.nome = nome;
		this.descrizione = descrizione;
		this.dataCreazione = Date.valueOf(LocalDate.now());
	}
	
	public Long getId() {
		return id;
	}
	public String getNome() {
		return nome;
	}
	public String getDescrizione() {
		return descrizione;
	}
	public Date getDataCreazione() {
		return dataCreazione;
	}
	public Set<Partecipazione> getPartecipazioni() {
		return partecipazioni;
	}
}
