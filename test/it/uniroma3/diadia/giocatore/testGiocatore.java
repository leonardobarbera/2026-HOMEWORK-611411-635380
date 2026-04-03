package it.uniroma3.diadia.giocatore;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.attrezzi.Attrezzo;

class testGiocatore {
	
	private Giocatore giocatore;
	private Borsa borsa;
	private Attrezzo spada;
	

	@BeforeEach
	void setUp() throws Exception {
		this.giocatore=new Giocatore();
		this.borsa=new Borsa();
		this.spada=new Attrezzo("Spada", 5);
	}

	//Test per il metodo get CFU
	
	@Test
	void testgetCfuIniziali() {
		assertEquals(20, this.giocatore.getCfu(),"getCfuIniziali has failed");
	}
	
	@Test
	void testgetCfuModificati() {
		this.giocatore.setCfu(10);
		assertEquals(10, this.giocatore.getCfu(),"getcfuModeificati has failed");
	}
	
	//Test per il metodo get borsa
	
	@Test
	void testgetBorsaDefault() {
		assertNotNull(this.giocatore.getBorsa(),"getBorsaDefault has failed");
	}
	@Test
	void testgetBorsaModificata() {
		this.giocatore.setBorsa(borsa);
		assertEquals(this.borsa, this.giocatore.getBorsa(), "getBorsaModificata has failed");
	}
	
	@Test
	void testgetBorsaNull() {
		this.giocatore.setBorsa(null);
		assertNull(this.giocatore.getBorsa(), "getBorsaNull has failed");
	}
	
	//Test per il metodo prendi attrezzo borsa
	
	@Test
	void testprendiAttrezzoBorsaVuota() {
		assertNull(this.giocatore.prendiAttrezzoBorsa("Spada"),"prendiAttrezzoBorsaVuota has failed");
	}
	@Test
	void testprendiAttrezzoBorsa() {
		this.giocatore.lasciaAttrezzoBorsa(spada);
		assertEquals(spada,this.giocatore.prendiAttrezzoBorsa("Spada"), "prendiAttrezzoBorsaSpada has failed");
	}
	@Test
	void testprendiAttrezzoBorsaNonPresente() {
		assertNull(this.giocatore.prendiAttrezzoBorsa("Clava"),"prendiAttrezzoBorsaNonPresente has failed");
	}
	@Test
	void testprendiAttrezzoBorsaNull() {
		assertNull(this.giocatore.prendiAttrezzoBorsa(null),"prendiAttrezzoBorsaNull has failed");
	}
	
}