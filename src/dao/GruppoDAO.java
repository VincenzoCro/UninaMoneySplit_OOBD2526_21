package dao;

import entities.Profilo;

import java.util.List;

import entities.Gruppo;

public interface GruppoDAO {

	public List<Gruppo> getGruppiDi(Profilo profilo);
}
