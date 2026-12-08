package exceptions;

public class ProfiloNonTrovatoException extends ProfiloException {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public ProfiloNonTrovatoException () {
		super("L'username inserito non corrisponde a nessun utente.");
	}
}
