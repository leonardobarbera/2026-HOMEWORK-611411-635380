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
		Stanza stanza_normale = new Stanza("stanza_buia");
		stanza_normale.addAttrezzo(lanterna);
		
		assertEquals(stanza_normale.getDescrizione(), stanza_buia.getDescrizione(),"stanzaBuiaConAttrezzo has failed" );
		
	}
	
	@Test
	void teststanzaBuiaSenzaAttrezzo() {
		assertEquals("qui c'è buio pesto", stanza_buia.getDescrizione(),"stanzaBuiaSenzaAttrezzo has failed" );
	}
	
	@Test
	void teststanzaBuiaNessunAttrezzoIllumina() {
		
		Attrezzo occhiali = new Attrezzo ("occhiali",1);
		this.stanza_buia.addAttrezzo(occhiali);
		
		assertEquals("qui c'è buio pesto", stanza_buia.getDescrizione(),"stanzaBuiaNessunAttrezzoIllumina has failed" );
	
	}


}
