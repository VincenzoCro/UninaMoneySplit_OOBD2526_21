package entities;

import java.sql.Date;

public class Partecipazione {

	private Date dataCreazione;
	
	private Gruppo gruppo;
	private Profilo profilo;
	
	public Partecipazione(Profilo profilo, Gruppo gruppo) {
		this.profilo = profilo;
		this.gruppo = gruppo;
	}

	public Date getDataCreazione() {
		return dataCreazione;
	}

	public Gruppo getGruppo() {
		return gruppo;
	}

	public Profilo getProfilo() {
		return profilo;
	}
}
