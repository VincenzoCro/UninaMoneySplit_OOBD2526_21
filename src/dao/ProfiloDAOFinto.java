package dao;

import java.sql.SQLException;
import java.util.ArrayList;

import entities.Profilo;

public class ProfiloDAOFinto implements ProfiloDAO {
	
	@Override
	public Profilo getProfiloByUsername(String username) throws SQLException {
		// TODO Auto-generated method stub
		if (username == null)
			return null;
		for(Profilo p: DatabaseFinto.profili) {
			if (username.equals(p.getUsername()))
				return p;
		}
		return null;
	}

	@Override
	public void salvaProfilo(Profilo nuovoProfilo) {
		if (nuovoProfilo != null)
			DatabaseFinto.profili.add(nuovoProfilo);
		return;
	}
}
