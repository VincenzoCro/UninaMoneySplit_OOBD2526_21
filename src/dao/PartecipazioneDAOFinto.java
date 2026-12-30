package dao;

import entities.Gruppo;
import entities.Partecipazione;

public class PartecipazioneDAOFinto implements PartecipazioneDAO {

	@Override
	public int contaMembriGruppo(Gruppo gruppo) {
		int count = 0;
		for(Partecipazione p: DatabaseFinto.partecipazioni) {
			if(p.getGruppo().equals(gruppo))
				count++;
		}
		return count;
	}

}
