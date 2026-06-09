package it.uniroma3.diadia.ambienti;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class testLabirinto {
	
	private Stanza stanza_iniziale;
	private Stanza stanza_diversa;
	private Stanza stanza_finale;
	private Labirinto labirinto;
	
	@BeforeEach
	void setUp() throws Exception {
		this.stanza_iniziale = new Stanza("Atrio");
		this.stanza_diversa = new Stanza("Stanza diversa");
		this.stanza_finale = new Stanza("Biblioteca");

		this.labirinto = Labirinto.newBuilder()
				.addStanzaIniziale("Atrio")
				.addStanzaVincente("Biblioteca")
				.getLabirinto();
	}
	
	@Test
	void testgetEntrata() {
		assertEquals(this.stanza_iniziale.getNome(),
				this.labirinto.getStanzaIniziale().getNome(),
				"getEntrata has failed");
	}
	
	@Test
	void testgetEntrataSbagliata() {
		assertNotEquals(this.stanza_diversa.getNome(),
				this.labirinto.getStanzaIniziale().getNome(),
				"getEntrataSbagliata has failed");
	}
	
	@Test
	void testgetUscita() {
		assertEquals(this.stanza_finale.getNome(),
				this.labirinto.getStanzaVincente().getNome(),
				"getUscita has failed");
	}
	
	@Test
	void testgetUscitaSbagliata() {
		assertNotEquals(this.stanza_diversa.getNome(),
				this.labirinto.getStanzaVincente().getNome(),
				"getUscitaSbagliata has failed");
	}
}