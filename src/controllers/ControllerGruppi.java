package controllers;

import java.util.function.Supplier;

import boundaries.PannelloBase;
import boundaries.SchermataHome;
import dao.GruppoDAO;
import dao.InvitoDAO;
import dao.PartecipazioneDAO;
import dao.ProfiloDAO;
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
		// TODO Auto-generated constructor stub
		this.sessioneUtente = sessioneUtente;
		this.navigatore = navigatore;
		
		navigatore.impostaSchermataRadice(new Supplier<PannelloBase>() {
			@Override
			public PannelloBase get() {
				schermataHome = new SchermataHome(ControllerGruppi.this);
				return schermataHome;
			}
		});
	}
}
