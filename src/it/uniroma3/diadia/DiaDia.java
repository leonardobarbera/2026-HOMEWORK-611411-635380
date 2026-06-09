package it.uniroma3.diadia;

import java.util.*;

import it.uniroma3.diadia.ambienti.*;
import it.uniroma3.diadia.comandi.*;

/**
 * Classe principale di diadia, un semplice gioco di ruolo ambientato al dia.
 * Per giocare crea un'istanza di questa classe e invoca il metodo gioca.
 *
 * Questa e' la classe principale: crea e istanzia tutte le altre.
 *
 * @author docente di POO
 *         (da un'idea di Michael Kolling and David J. Barnes)
 *
 * @version base
 */

// Homework degli studenti 611411 e 635380

public class DiaDia {

	static final private String MESSAGGIO_BENVENUTO = "" +
			"Ti trovi nell'Universita', ma oggi e' diversa dal solito...\n" +
			"Meglio andare al piu' presto in biblioteca a studiare. Ma dov'e'?\n" +
			"I locali sono popolati da strani personaggi, " +
			"alcuni amici, altri... chissa!\n" +
			"Ci sono attrezzi che potrebbero servirti nell'impresa:\n" +
			"puoi raccoglierli, usarli, posarli quando ti sembrano inutili\n" +
			"o regalarli se pensi che possano ingraziarti qualcuno.\n\n" +
			"Per conoscere le istruzioni usa il comando 'aiuto'.";

	private Partita partita;
	private IO io;
	private FabbricaDiComandi factory;

	public DiaDia(Labirinto labirinto, IO io) {
		this.partita = new Partita(labirinto);
		this.io = io;
		this.factory = new FabbricaDiComandiIntrospettiva();
	}

	public void gioca() {
		io.mostraMessaggio(MESSAGGIO_BENVENUTO);

		do {
			
			String istruzione = this.io.leggiRiga();
			this.processaIstruzione(istruzione);
		} while (!this.partita.isFinita());
	
	}

	/**
	 * Processa una istruzione.
	 *
	 * @return true se la partita e' finita, false altrimenti
	 */
	private boolean processaIstruzione(String istruzione) {
		Comando comandoDaEseguire = this.factory.costruisciComando(istruzione);
		comandoDaEseguire.esegui(this.partita);

		if (this.partita.vinta())
			this.io.mostraMessaggio("Hai vinto!");

		if (!this.partita.giocatoreIsVivo())
			this.io.mostraMessaggio("Hai esaurito i CFU :( ");

		return this.partita.isFinita();
	}

	public static void main(String[] argc) {	

		Labirinto labirinto = null;

		try {
			labirinto = new Labirinto("labirinto.txt");
		} catch (Exception e) {
			System.out.println("Errore nel caricamento del labirinto.");
			e.printStackTrace();
			return;
		}
		
		try(Scanner scannerDiLinee = new Scanner(System.in)){
			IO io = new IOConsole(scannerDiLinee);
			DiaDia gioco = new DiaDia(labirinto, io);
			gioco.gioca();
			
		}

	}
}