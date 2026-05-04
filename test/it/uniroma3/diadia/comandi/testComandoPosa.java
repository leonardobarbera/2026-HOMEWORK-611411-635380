package it.uniroma3.diadia.comandi;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.attrezzi.Attrezzo;


class testComandoPosa {
	
	private Partita partita;
	private ComandoPosa comando;
	private Attrezzo spada;

	@BeforeEach
	void setUp() throws Exception {
		this.partita = new Partita();
		this.comando = new ComandoPosa();
		this.spada = new Attrezzo("spada",5);
		this.partita.getGiocatore().getBorsa().addAttrezzo(spada);
	}

	@Test
	void testposa() {
		this.comando.setParametro("spada");
		this.comando.esegui(this.partita);		
		
		assertTrue(this.partita.getStanzaCorrente().hasAttrezzo("spada"), "posa has failed");
	}
	
	@Test
	void testposaOggettoInesistente() {
		
		this.comando.setParametro("clava");
		this.comando.esegui(this.partita);
		assertFalse(this.partita.getStanzaCorrente().hasAttrezzo("clava"),"posaOggettoInesistente has failed");
	}
	
	@Test
	void testposaOggettoNull() {
		
		this.comando.setParametro(null);
		this.comando.esegui(this.partita);
		assertFalse(this.partita.getStanzaCorrente().hasAttrezzo(null),"posaOggettoNull has failed");
	}

}
