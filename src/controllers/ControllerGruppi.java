package controllers;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

import boundaries.PannelloBase;
import boundaries.SchermataHome;
import dao.GruppoDAO;
import dao.GruppoDAOFinto;
import dao.InvitoDAO;
import dao.PartecipazioneDAO;
import dao.PartecipazioneDAOFinto;
import dao.ProfiloDAO;
import entities.Gruppo;
import entities.SessioneUtente;

public class ControllerGruppi {

	private final SessioneUtente sessioneUtente;
	private ProfiloDAO profiloDAO;
	private InvitoDAO invitoDAO;
	private PartecipazioneDAO partecipazioneDAO;
	private GruppoDAO gruppoDAO;
	private final Navigatore navigatore;
	private SchermataHome schermataHome;
	
	public ControllerGruppi(SessioneUtente sessioneUtente, Navigatore navigatore) {
		this.sessioneUtente = sessioneUtente;
		this.navigatore = navigatore;
		this.gruppoDAO = new GruppoDAOFinto();
		this.partecipazioneDAO = new PartecipazioneDAOFinto();
		
		navigatore.impostaSchermataRadice(new Supplier<PannelloBase>() {
			@Override
			public PannelloBase get() {
				schermataHome = new SchermataHome(ControllerGruppi.this);
				popolaListaGruppi();
				return schermataHome;
			}
		});
	}
	
	private void popolaListaGruppi() {
		List<Gruppo> gruppi = new ArrayList<>();
		gruppi = gruppoDAO.getGruppiDi(sessioneUtente.getProfiloLoggato());
		
		if(gruppi.isEmpty())
			schermataHome.mostraNessunGruppo();
		else {
			schermataHome.svuotaListaGruppi();
			for (Gruppo g: gruppi) {
				int numeroMembri = partecipazioneDAO.contaMembriGruppo(g);
				schermataHome.aggiungiRigaGruppo(g.getId(), g.getNome(), g.getDescrizione(), numeroMembri, g.getDataCreazione());
			}
		}	
	}

	public void gruppoSelezionato(Long idGruppo) {
		// TODO Auto-generated method stub
		
	}
}
