package it.uniroma3.diadia.comandi;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.Partita;

class testComandoVai {

	private Partita partita;
	private ComandoVai comando;
	
	@BeforeEach
	void setup() throws Exception {
		partita = new Partita();
		comando = new ComandoVai();
		
	
	}

	@Test
	void testvaiSud() {
		this.comando.setParametro("sud");
		this.comando.esegui(this.partita);
		assertEquals("Aula N10" , this.partita.getStanzaCorrente().getNome(),"vaiSud has failed");
	}
	
	@Test 
	void testvaiNord() {
		this.comando.setParametro("nord");
		this.comando.esegui(this.partita);
		assertEquals("Biblioteca" , this.partita.getStanzaCorrente().getNome(),"vaiNord has failed");
		
	}
	
	@Test 
	void testvaiDirezioneInesistente() {
		this.comando.setParametro("nord-est");
		this.comando.esegui(this.partita);
		assertEquals("Atrio" , this.partita.getStanzaCorrente().getNome(),"DirezioneInesistente has failed ");
		
	}
	
	@Test 
	void testvaiDirezioneNull() {
		this.comando.setParametro(null);
		this.comando.esegui(this.partita);
		assertEquals("Atrio" , this.partita.getStanzaCorrente().getNome(),"vaiDirezioneNull has failed");
		
	}
	

}
