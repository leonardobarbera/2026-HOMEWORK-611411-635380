package it.uniroma3.diadia;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class testPartita {
	
	private Partita partita;
	

	
	
	@BeforeEach
	void setUp() throws Exception {
		this.partita = new Partita();
		
	}
	
	//Test per il metodo is finita
	@Test
	void testisFinitaFalse() {
		assertFalse(partita.isFinita(),"isFinitaFalse has failed ");
	}
	@Test
	void testisFinitaTrue() {
		partita.setFinita();
		assertTrue(partita.isFinita(),"isFinitaTrue has Failed");
	}
	
	@Test
	void testisFinitaCfuTerminati() {
		partita.getGiocatore().setCfu(0);
		assertTrue(partita.isFinita(),"isFinitaCfuTerminati has failed");
	}
	
	@Test
	void testisFinitaStanzaVincente() {
		this.partita.setStanzaCorrente(this.partita.getLabirinto().getStanzaVincente());
		assertTrue(this.partita.isFinita(),"isFinitaStanzaVincente has finished");

	}
	
	//Test per il metodo vinta
	
	@Test
	void testvintaTrue() {
		this.partita.setStanzaCorrente(this.partita.getLabirinto().getStanzaVincente());
		assertTrue(this.partita.vinta(),"vintaTrue has finished");
	}
	@Test
	void testvintaFalse() {
		assertFalse(this.partita.vinta(),"vintaFalse has failed");
	}
	
	

	
}
