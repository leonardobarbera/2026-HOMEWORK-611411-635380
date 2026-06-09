package it.uniroma3.diadia.ambienti;
import it.uniroma3.diadia.attrezzi.*;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.*;

class testStanza {
	
	private Stanza centro;
	private Stanza sopra;
	private Attrezzo spada;
	private Attrezzo osso;


	@BeforeEach
	void setUp() throws Exception {
		
		this.centro = new Stanza("Centro");
		this.sopra = new Stanza("Sopra");
		this.spada = new Attrezzo("Spada",4);
		this.osso = new Attrezzo("Osso",2);
		
		
		this.centro.impostaStanzaAdiacente(Direzione.NORD, this.sopra);
		this.centro.addAttrezzo(this.spada);
		
	}
	
	//Test per il metodo getStanzaAdiacente 	
	
	@Test 
	void testgetStanzaSopra() {
		assertEquals(sopra, this.centro.getStanzaAdiacente(Direzione.NORD),"getStanzaSopra has failed");
	}
	
	@Test
	void testgetStanzaStanzaInesistente() {
		assertNull(this.centro.getStanzaAdiacente(Direzione.EST),"getStanzaStanzaInsesitente has failed");
	}
	
	@Test
	void testgetStanzaDirezioneNonValida() {
		assertNull(this.centro.getStanzaAdiacente(null),"getStanzaDirezioneNonValida has failed");
	} 
	
	//Test per il metodo has attrezzo
	
	@Test
	void testhasAttrezzo(){
		assertTrue(this.centro.hasAttrezzo("Spada"),"hasAttrezzo has failed");
	}
	
	@Test
	void testhasAttrezzoInesistente() {
		assertFalse(this.centro.hasAttrezzo("Clava"),"hasAttrezzoInesistente has failed");	
	}
	
	@Test
	void testhasAttrezzoNonValido() {
		assertFalse(this.centro.hasAttrezzo(null),"hasAttrezzoNonValido has failed");
	}
	
	//Test per il metodo get attrezzo
	
	@Test
	void testgetAttrezzoSpada() {
		assertEquals(spada,this.centro.getAttrezzo("Spada"),"getAttrezzoSpada has failed");
	}
	
	@Test
	void testgetAttrezzoInesistente() {
		assertNull(this.centro.getAttrezzo("Clava"),"getAttrezzoInesistente has failed");
		
	}
	
	@Test
	void testgetAttrezzoNonValido() {
		assertNull(this.centro.getAttrezzo(null),"getAttrezzoNonValido has failed");
	}
	
	@Test
	void testgetAttrezziStanzaVuota() {
	    assertTrue(this.sopra.getAttrezzi().isEmpty(), "getAttrezziStanzaVuota has failed");
	}
		
	//Test per il metodo get direzioni
	
	@Test
	void testgetDirezioni() {
		List<Direzione> direzioni_local = this.centro.getDirezioni();
		
		assertEquals(1, direzioni_local.size());
	    assertTrue(direzioni_local.contains(Direzione.NORD),"getDirezioni has failed ");	
	 }
	
	@Test
	void testgetDirezioniInesistenti() {
		assertEquals(0, this.sopra.getDirezioni().size());
	}
	
	//Test per il metodo add attrezzo 
	
	@Test
	void testaddAttrezzoReturnTrue() {
		assertTrue(this.centro.addAttrezzo(osso),"addAttrezzoReturnTrue has failed");
	}
	
	@Test
	void testhasAttrezzoDopoAdd() {
	    this.centro.addAttrezzo(this.osso);
	    assertTrue(this.centro.hasAttrezzo("Osso"));
	}
	
	@Test
	void testgetAttrezzoDopoAdd() {
	    this.centro.addAttrezzo(this.osso);
	    assertEquals(this.osso, this.centro.getAttrezzo("Osso"));
	}
	
	@Test
	void testaddAttrezzoNull() {
	    assertFalse(this.centro.addAttrezzo(null), "addAttrezzoNull has failed");
	}
	
	@Test
	void testaddAttrezzoDuplicato() {
	    Attrezzo altraSpada = new Attrezzo("Spada", 10);
	    assertFalse(this.centro.addAttrezzo(altraSpada));
	}
	
	//Test per il metodo remove
	
	@Test
	void testremoveAttrezzoPresente() {
		assertTrue(this.centro.removeAttrezzo(spada),"removeAttrezzoPresente has failed");
	}
	
	@Test
	void testremoveAttrezzoNonPresente() {
		assertFalse(this.centro.removeAttrezzo(osso),"removeAttrezzoNonPresente has failed");
	}
	
	@Test
	void testremoveAttrezzoNull() {
		assertFalse(this.centro.removeAttrezzo(null),"removeAttrezzoNull has failed");
	}
	

}
	
	
	
	


