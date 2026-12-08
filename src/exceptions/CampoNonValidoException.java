package exceptions;

public class CampoNonValidoException extends AppException {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public CampoNonValidoException (String messaggio) {
		super(messaggio);
	}
}
