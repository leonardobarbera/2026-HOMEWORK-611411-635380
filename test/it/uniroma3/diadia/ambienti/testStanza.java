package it.uniroma3.diadia.ambienti;
import it.uniroma3.diadia.attrezzi.*;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class testStanza {
	
	private Stanza centro;
	private Stanza sopra;
	private Attrezzo spada;
	private String[] direzioni;
	private Attrezzo osso;


	@BeforeEach
	void setUp() throws Exception {
		
		this.centro = new Stanza("Centro");
		this.sopra = new Stanza("Sopra");
		this.spada = new Attrezzo("Spada",4);
		this.osso = new Attrezzo("Osso",2);
		
		
		this.centro.impostaStanzaAdiacente("nord", this.sopra);
		this.centro.addAttrezzo(this.spada);
		
		this.direzioni = new String[] {"nord"};
	
		
	}
	
	//Test per il metodo getStanzaAdiacente 	
	
	@Test 
	void testgetStanzaSopra() {
		assertEquals(sopra, this.centro.getStanzaAdiacente("nord"),"getStanzaSopra has failed");
	}
	
	@Test
	void testgetStanzaStanzaInesistente() {
		assertNull(this.centro.getStanzaAdiacente("est"),"getStanzaStanzaInsesitente has failed");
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
		
	//Test per il metodo get direzioni
	
	@Test
	void testgetDirezioni() {
	    assertArrayEquals(this.direzioni, this.centro.getDirezioni(), "getDirezioni has failed");
	}
	
	@Test
	void testgetDirezioniInesistenti() {
	    assertArrayEquals(new String[0], this.sopra.getDirezioni(), "getDirezioniInesistenti has failed");		
	}
	
	//Test per il metodo add attrezzo 
	
	@Test
	void testaddAttrezzo(){
		
		assertTrue(centro.addAttrezzo(osso),"addAttrezzo has failed");	
	}
	
	@Test 
	void testaddAttrezzoStanzaPiena() {
		for(int i = 0;i<9;i++){
			this.centro.addAttrezzo(spada);
		}
		
		assertFalse(this.centro.addAttrezzo(osso),"addAttrezzoStanzaPiena has failed");	
	}
	
	
		
	

}
	
	
	
	


