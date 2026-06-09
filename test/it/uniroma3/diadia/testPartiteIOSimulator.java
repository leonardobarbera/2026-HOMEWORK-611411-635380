package it.uniroma3.diadia;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.ambienti.Labirinto;

class testPartiteIOSimulator {

	private Labirinto labirinto;

	@BeforeEach
	void setUp() throws Exception {
		this.labirinto = Labirinto.newBuilder()
                .addStanzaIniziale("Atrio")
                .addStanzaVincente("Biblioteca")
                .addAdiacenza("Atrio", "Biblioteca", "nord")
                .getLabirinto();
	}

	@Test
	void testPartitaVaiInStanzaVincente() {
	    List<String> comandi = new LinkedList<>();
	    comandi.add("vai nord");

	    IOSimulator io = new IOSimulator(comandi);

	    DiaDia gioco = new DiaDia(this.labirinto, io);
	    gioco.gioca();

	    assertTrue(io.getMessaggiProdotti().toString().contains("Hai vinto!"),
	    		"PartitaVaiInStanzaVincente has failed");
	}
	
	@Test
	void testPartitaTerminataConComandoFine() {
		List<String> comandi = new LinkedList<>();
	    comandi.add("fine");
	    
	    IOSimulator io = new IOSimulator(comandi);

	    DiaDia gioco = new DiaDia(this.labirinto, io);
	    gioco.gioca();
	    
	    assertFalse(io.getMessaggiProdotti().toString().contains("Hai vinto!"),
	    		"PartitaTerminataConComandoFine has failed");
	}
	
	@Test 
	void testPartitaDirezioneInesistentePoiVince() {
		List<String> comandi = new LinkedList<>();
	    comandi.add("nord-ovest");
	    comandi.add("nord");
	    
	    IOSimulator io = new IOSimulator(comandi);

	    DiaDia gioco = new DiaDia(this.labirinto, io);
	    gioco.gioca();
	    
	    assertFalse(io.getMessaggiProdotti().toString().contains("Hai vinto!"),
	    		"PartitaDirezioneInesistentePoiVince has failed");
	}
}