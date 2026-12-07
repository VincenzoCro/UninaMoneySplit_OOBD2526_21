package exceptions;

public class PasswordErrataException extends ProfiloException {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public PasswordErrataException () {
		super("Password errata.");
	}
}
