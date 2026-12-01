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
}
