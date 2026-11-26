package exceptions;

public class PasswordsInseriteDifferentiException extends RegistrazioneException {

	public PasswordsInseriteDifferentiException () {
		super("Le due password inserite sono diverse.");
	}
}
