package dao;

import java.util.ArrayList;

import entities.Gruppo;
import entities.Partecipazione;
import entities.Profilo;

class DatabaseFinto {

	static final ArrayList<Profilo> profili = new ArrayList<>();
	static final ArrayList<Gruppo> gruppi = new ArrayList<>();
	static final ArrayList<Partecipazione> partecipazioni = new ArrayList<>();

	static {
		Profilo vincenzo = new Profilo("Vincenzo", "1234".toCharArray());
		Profilo giovanni = new Profilo("Giovanni", "4321".toCharArray());
		Profilo ciruzzo = new Profilo("Ciruzzo", "4321".toCharArray());
		Profilo gennaro = new Profilo("Gennaro", "4321".toCharArray());
		Profilo mariarita = new Profilo("MariaritAAAAAA", "4321".toCharArray());
		Profilo dommario = new Profilo("Dommario", "4321".toCharArray());
		Profilo antonio = new Profilo("Antonio Belpaese", "4321".toCharArray());

		profili.add(vincenzo);
		profili.add(giovanni);
		profili.add(ciruzzo);
		profili.add(gennaro);
		profili.add(mariarita);
		profili.add(dommario);
		profili.add(antonio);

		Gruppo forzaNapoli = new Gruppo(12L, "ForzaNapoli", "O ciucc e' ferito, ma nun e' mmuort!");
		Gruppo hamburgeria = new Gruppo(14L, "Hamburgeria", "Solamente il meglio del sud Italia! provare per credere, e favorire, s'intende!AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA");

		gruppi.add(forzaNapoli);
		gruppi.add(hamburgeria);

		// ForzaNapoli (id 12L) -> 4 membri
		partecipazioni.add(new Partecipazione(vincenzo, forzaNapoli));
		partecipazioni.add(new Partecipazione(giovanni, forzaNapoli));
		partecipazioni.add(new Partecipazione(ciruzzo, forzaNapoli));
		partecipazioni.add(new Partecipazione(gennaro, forzaNapoli));

		// Hamburgeria (id 14L) -> 3 membri
		partecipazioni.add(new Partecipazione(vincenzo, hamburgeria));
		partecipazioni.add(new Partecipazione(mariarita, hamburgeria));
		partecipazioni.add(new Partecipazione(dommario, hamburgeria));

		// Antonio Belpaese resta volutamente senza partecipazioni (0 gruppi)
	}

	private DatabaseFinto() {
	}
}
