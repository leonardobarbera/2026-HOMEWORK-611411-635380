package it.uniroma3.diadia.comandi;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.ambienti.Labirinto;

class testComandoVai {

	private Partita partita;
	private ComandoVai comando;	
	
	@BeforeEach
	void setup() throws Exception {
		Labirinto labirinto = Labirinto.newBuilder()
				.addStanzaIniziale("Atrio")
				.addStanzaVincente("Biblioteca")
				.addStanza("Aula N10")
				.addAdiacenza("Atrio", "Biblioteca", "nord")
				.addAdiacenza("Atrio", "Aula N10", "sud")
				.getLabirinto();

		this.partita = new Partita(labirinto);
		this.comando = new ComandoVai();
	}

	@Test
	void testvaiSud() {
		this.comando.setParametro("sud");
		this.comando.esegui(this.partita);
		assertEquals("Aula N10", this.partita.getStanzaCorrente().getNome(), "vaiSud has failed");
	}
	
	@Test 
	void testvaiNord() {
		this.comando.setParametro("nord");
		this.comando.esegui(this.partita);
		assertEquals("Biblioteca", this.partita.getStanzaCorrente().getNome(), "vaiNord has failed");
	}
	
	@Test 
	void testvaiDirezioneInesistente() {
		this.comando.setParametro("nord-est");
		this.comando.esegui(this.partita);
		assertEquals("Atrio", this.partita.getStanzaCorrente().getNome(), "vaiDirezioneInesistente has failed");
	}
	
	@Test 
	void testvaiDirezioneNull() {
		this.comando.setParametro(null);
		this.comando.esegui(this.partita);
		assertEquals("Atrio", this.partita.getStanzaCorrente().getNome(), "vaiDirezioneNull has failed");
	}
	
	@Test
	void testmonolocaleComandoVai() {
		Labirinto monolocale = Labirinto.newBuilder()
				.addStanzaIniziale("Cucina")
				.addStanzaVincente("Cucina")
				.getLabirinto();

		Partita partita2 = new Partita(monolocale);
		
		this.comando.setParametro("nord");
		this.comando.esegui(partita2);

		assertEquals("Cucina", partita2.getStanzaCorrente().getNome(), "monolocaleComandoVai has failed");
	}
	
	@Test
	void testbilocaleComandoVai() {
		Labirinto bilocale = Labirinto.newBuilder()
				.addStanzaIniziale("Cucina")
				.addStanzaVincente("Salone")
				.addAdiacenza("Cucina", "Salone", "nord")
				.getLabirinto();

		Partita partita2 = new Partita(bilocale);
		
		this.comando.setParametro("nord");
		this.comando.esegui(partita2);

		assertEquals("Salone", partita2.getStanzaCorrente().getNome(), "bilocaleComandoVai has failed");
	}
	
	@Test
	void testappartamentoComandoVai() {
		Labirinto appartamento = Labirinto.newBuilder()
				.addStanzaIniziale("Cucina")
				.addStanzaVincente("Salone")
				.addStanza("Camera")
				.addStanza("Bagno")
				.addAdiacenza("Cucina", "Salone", "nord")
				.addAdiacenza("Salone", "Camera", "est")
				.addAdiacenza("Camera", "Bagno", "ovest")
				.getLabirinto();

		Partita partita2 = new Partita(appartamento);
		
		this.comando.setParametro("nord");
		this.comando.esegui(partita2);

		this.comando.setParametro("est");
		this.comando.esegui(partita2);

		this.comando.setParametro("ovest");
		this.comando.esegui(partita2);
		
		assertEquals("Bagno", partita2.getStanzaCorrente().getNome(), "appartamentoComandoVai has failed");
	}
}