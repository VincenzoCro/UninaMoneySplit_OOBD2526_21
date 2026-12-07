package exceptions;

public class PasswordsDifferentiException extends CampoNonValidoException {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public PasswordsDifferentiException () {
		super("Le due password inserite sono diverse.");
	}
}