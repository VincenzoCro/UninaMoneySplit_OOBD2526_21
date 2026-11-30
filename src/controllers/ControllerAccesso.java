package controllers;

import java.sql.SQLException;
import java.util.Arrays;

import boundaries.MainFrame;
import boundaries.SchermataAccesso;
import boundaries.SchermataRegistrazione;
import dao.ProfiloDAO;
//import dao.ProfiloDAOFinto;
import entities.Profilo;
import entities.SessioneUtente;
import exceptions.AccessoException;
import exceptions.CredenzialiErrateException;
import exceptions.PasswordErrataException;
import exceptions.PasswordsInseriteDifferentiException;
import exceptions.ProfiloNonTrovatoException;
import exceptions.RegistrazioneException;
import exceptions.UsernameNonDisponibileException;

public class ControllerAccesso {
	
	private SessioneUtente sessioneUtente;
	private ProfiloDAO profiloDAO;
	private MainFrame mainFrame;
	private SchermataAccesso schermataAccesso;
	private SchermataRegistrazione schermataRegistrazione;

	public static void main(String[] args) {
		
		ControllerAccesso controllerAccesso = new ControllerAccesso();
	}
	
	public ControllerAccesso() {
		sessioneUtente = new SessioneUtente();
		
		mainFrame = new MainFrame();
		schermataAccesso = new SchermataAccesso(this);
		
		mainFrame.cambiaSchermata(schermataAccesso);
		mainFrame.setVisible(true);
	}

	public void loginProfilo(String username, char[] password) {
		
		try {
			validaCredenziali(username, password);
			
			Profilo profiloTrovato = profiloDAO.getProfiloByUsername(username);
			
			if (profiloTrovato == null)
				throw new ProfiloNonTrovatoException();
			
			char[] veraPassword = profiloTrovato.getPassword();
			if (!Arrays.equals(password, veraPassword))
				throw new PasswordErrataException();
			
			sessioneUtente.setProfiloLoggato(profiloTrovato);
			schermataAccesso.mostraInfo("Successo", "Login effettuato.");
//			mainFrame.cambiaSchermata(new SchermataHome());
			
		}
		catch (AccessoException e) {
			schermataAccesso.mostraErrore("Errore di accesso.", e.getMessage());
		}
		catch (SQLException e) {
			e.printStackTrace();
			schermataAccesso.mostraErrore("Errore database", "Errore di connessione al database.");
		}
		finally {
			if (password != null)
				Arrays.fill(password, '\0');
		}
	}
	
	private void validaCredenziali(String username, char[] password) throws CredenzialiErrateException{
		validaCampo(username);
		validaCampo(password);
	}
	
	private void validaCredenziali(String username, char[] password, char[] passwordRipetuta) throws CredenzialiErrateException{
		validaCampo(username);
		validaCampo(password);
		validaCampo(passwordRipetuta);
	}
	
	private void validaCampo(String username) throws CredenzialiErrateException {
	
		if (username == null || username.isBlank())
			throw new CredenzialiErrateException("Inserire username.");
		//Regole sulla lunghezza dei campi future
	}
	
	private void validaCampo(char[] password) throws CredenzialiErrateException {
		
		if (password == null || password.length == 0)
			throw new CredenzialiErrateException("Inserire password.");
		//Regole sulla lunghezza dei campi future
	}
	
	public void registraProfilo(String username, char[] password, char[] passwordRipetuta) {
		try {
			//Rimozione degli spazi iniziali e finali
			if (username != null)
				username = username.trim();
			
			validaCredenziali(username, password, passwordRipetuta);
			if (!Arrays.equals(password, passwordRipetuta))
				throw new PasswordsInseriteDifferentiException();
			
			if (profiloDAO.getProfiloByUsername(username) != null)
				throw new UsernameNonDisponibileException();
			
			Profilo nuovoProfilo = new Profilo(username, password);
			profiloDAO.salvaProfilo(nuovoProfilo);
			
			schermataRegistrazione.mostraInfo("Successo", "Registrazione effettuata.");
			
			schermataAccesso = new SchermataAccesso(this);
			mainFrame.cambiaSchermata(schermataAccesso);
		}
		catch (AccessoException e) {
			schermataRegistrazione.mostraErrore("Registrazione non riuscita.", e.getMessage());
		}
		catch (RegistrazioneException e) {
			schermataRegistrazione.mostraErrore("Registrazione non riuscita.", e.getMessage());
		}
		catch (SQLException e) {
			e.printStackTrace();
			schermataRegistrazione.mostraErrore("Errore database", "Errore di connessione al database.");
		}
		finally {
			//Pulizia delle password conservate in memoria
			if (password != null)
				Arrays.fill(password, '\0');
			if (passwordRipetuta != null)
				Arrays.fill(passwordRipetuta, '\0');
		}
	}

	public void navigaASchermataRegistrazione() {
		schermataRegistrazione = new SchermataRegistrazione(this);
		mainFrame.cambiaSchermata(schermataRegistrazione);
	}

	public void navigaASchermataAccesso() {
		schermataAccesso = new SchermataAccesso(this);
		mainFrame.cambiaSchermata(schermataAccesso);
	}

}
