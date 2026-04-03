package it.uniroma3.diadia.ambienti;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class testLabirinto {
	
	private final Stanza stanza_iniziale = new Stanza("Atrio");
	private final Stanza stanza_diversa = new Stanza("Stanza diversa");
	private final Stanza stanza_finale = new Stanza("Biblioteca");
	private final Labirinto labirinto = new Labirinto();
	
	
	//Test per il metodo get entrata

	@Test
	void testgetEntrata() {
		assertEquals(this.stanza_iniziale.getNome(),this.labirinto.getEntrata().getNome(),"getEntrata has failed");
	}
	
	@Test
	void testgetEntrataSbagliata() {
		assertNotEquals(this.stanza_diversa.getNome(),this.labirinto.getEntrata().getNome(),"getEntrataSbagliata has failed");
	}
	
	//Test per il metodo get uscita
	
	@Test
	void testgetUscita() {
		assertEquals(this.stanza_finale.getNome(),this.labirinto.getUscita().getNome(),"getUscita has failed");
	}
	
	@Test
	void testgetUscitaSbagliata() {
		assertNotEquals(this.stanza_diversa.getNome(),this.labirinto.getUscita().getNome(),"getUscitaSbagliata has failed");
	}
	

}
