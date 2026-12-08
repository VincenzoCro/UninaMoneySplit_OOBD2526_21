package exceptions;

public class UsernameNonDisponibileException extends ProfiloException {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public UsernameNonDisponibileException () {
		super("L'username inserito non è disponibile.");
	}
}
