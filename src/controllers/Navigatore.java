package controllers;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.function.Supplier;

import boundaries.MainFrame;
import boundaries.PannelloBase;

public class Navigatore {

	private final MainFrame mainFrame;
	private final Deque<Supplier<PannelloBase>> cronologia = new ArrayDeque<>();
	
	public Navigatore(MainFrame mainFrame) {
		this.mainFrame = mainFrame;
	}
	
	public void impostaSchermataRadice(Supplier<PannelloBase> creatoreSchermata) {
		cronologia.clear();
		navigaA(creatoreSchermata);
	}
	
	public void navigaA(Supplier<PannelloBase> creatoreSchermata) {
		cronologia.push(creatoreSchermata);
		PannelloBase nuovoPannello = creatoreSchermata.get();
		mainFrame.cambiaSchermata(nuovoPannello);
	}
	
	public void tornaIndietro() {
		if (cronologia.size() > 1) {
			cronologia.pop();
			mainFrame.cambiaSchermata(cronologia.peek().get());
		}
	}
}

