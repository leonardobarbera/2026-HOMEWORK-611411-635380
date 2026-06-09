package it.uniroma3.diadia.ambienti;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.attrezzi.Attrezzo;

class testStanzaBuia {
	
	private StanzaBuia stanza_buia;
	private Attrezzo lanterna;
	
	@BeforeEach
	void setUp() throws Exception {
		this.stanza_buia = new StanzaBuia("stanza_buia","lanterna");
		this.lanterna = new Attrezzo("lanterna",3);
	}

	@Test
	void teststanzaBuiaConAttrezzo() {
		
		stanza_buia.addAttrezzo(lanterna);
		String descrizione = stanza_buia.getDescrizione();
		assertFalse(descrizione.contains("buio pesto"),"stanzaBuiaConAttrezzo has failed" );
		assertTrue(descrizione.contains("lanterna"),"stanzaBuiaConAttrezzo has failed");
		assertTrue(descrizione.contains("stanza_buia"),"stanzaBuiaConAttrezzo has failed");
		
		
	}
	
	@Test
	void teststanzaBuiaSenzaAttrezzo() {
		assertEquals("qui c'è buio pesto...prova ad illuminare la stanza lasciando qualcosa che la illumini", stanza_buia.getDescrizione(),"stanzaBuiaSenzaAttrezzo has failed" );
	}
	
	@Test
	void teststanzaBuiaNessunAttrezzoIllumina() {
		
		Attrezzo occhiali = new Attrezzo ("occhiali",1);
		this.stanza_buia.addAttrezzo(occhiali);
		
		assertEquals("qui c'è buio pesto...prova ad illuminare la stanza lasciando qualcosa che la illumini", stanza_buia.getDescrizione(),"stanzaBuiaNessunAttrezzoIllumina has failed" );
	
	}


}
