package exceptions;

public class UsernameNonDisponibileException extends RegistrazioneException {

	public UsernameNonDisponibileException () {
		super("L'username inserito non è disponibile.");
	}
}
