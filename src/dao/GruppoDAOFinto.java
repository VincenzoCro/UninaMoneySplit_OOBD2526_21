package dao;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import entities.Gruppo;
import entities.Partecipazione;
import entities.Profilo;

public class GruppoDAOFinto implements GruppoDAO {

	@Override
	public List<Gruppo> getGruppiDi(Profilo profilo) {
		ArrayList<Gruppo> risultato = new ArrayList<>();
		for (Partecipazione p: DatabaseFinto.partecipazioni) {
			if (p.getProfilo().equals(profilo)) {
				risultato.add(p.getGruppo());
			}
		}
		return risultato;
	}
}
