package it.uniroma3.diadia.ambienti;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.attrezzi.Attrezzo;

class testStanzaMagica {
	
	private StanzaMagica stanza;
	private Attrezzo spada;
	private Attrezzo clava;

	@BeforeEach
	void setUp() throws Exception {
		this.stanza = new StanzaMagica("N11",1);
		this.spada = new Attrezzo("spada", 5);
		this.clava = new Attrezzo("clava",3);
		this.stanza.addAttrezzo(spada);
		this.stanza.addAttrezzo(clava);
		
		
		
	}

	@Test
	void testattrezzoSogliaNonSuperata() {
		assertEquals("spada",this.stanza.getAttrezzo("spada").getNome(),"attrezzoSogliaNonSuperata has failed");
	}
	
	@Test
	void testattrezzoSogliaSuperata() {
		assertEquals("avalc",this.stanza.getAttrezzo("avalc").getNome(),"attrezzoSogliaSuperata has failed");
	}
	
	@Test
	void testattrezzoOriginaleNonPresenteDopoTrasformazione() {
		assertNull(this.stanza.getAttrezzo("clava"),"attrezzoOriginaleNonPresenteDopoTrasformazione has failed");
	}
	
	@Test
	void testpesoAttrezzoSogliaNonSuperata() {
		assertEquals(5,this.stanza.getAttrezzo("spada").getPeso(),"pesoAttrezzoSogliaNonSuperata has failed");
	}
	
	@Test
	void testpesoAttrezzoSogliaSuperata() {
		assertEquals(6,this.stanza.getAttrezzo("avalc").getPeso(),"pesoAttrezzoSogliaSuperata has failed");
	}
	
	


}
