package dao;

import java.sql.SQLException;

import entities.Gruppo;

public interface PartecipazioneDAO {

	public int contaMembriGruppo(Gruppo gruppo) throws SQLException;
}
