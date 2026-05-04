package it.uniroma3.diadia.comandi;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.Partita;

class testComandoPrendi {
	private ComandoPrendi comando;
	private Partita partita;

	@BeforeEach
	void setUp() throws Exception {
		comando=new ComandoPrendi();
		partita=new Partita();
	}

	@Test
	void testprendiOsso() {
		comando.setParametro("osso");
		comando.esegui(partita);
		assertNull(this.partita.getStanzaCorrente().getAttrezzo("osso"),"prendiOsso has failed");
	}

	@Test 
	void testprendiOggettoInesistente() {
		comando.setParametro("spada");
		comando.esegui(partita);
		assertFalse(this.partita.getGiocatore().getBorsa().hasAttrezzo("spada"),"prendiOggettoInesistente has failed");
	}


	@Test 
	void testprendiNull() {
		comando.setParametro(null);
		comando.esegui(partita);
		assertEquals("osso",this.partita.getStanzaCorrente().getAttrezzo("osso").getNome(),"prendiNull has failed");
	}






}

