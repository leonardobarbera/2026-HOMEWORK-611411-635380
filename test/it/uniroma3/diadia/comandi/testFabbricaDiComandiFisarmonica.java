package it.uniroma3.diadia.comandi;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class testFabbricaDiComandiFisarmonica {
	private FabbricaDiComandiFisarmonica factory;
	private Comando comando;
	
	@BeforeEach
	void setUp() throws Exception {
		this.factory = new FabbricaDiComandiFisarmonica();
		
	}

	@Test
	void testcomandoAiuto() {
		comando = factory.costruisciComando("aiuto");
		assertEquals("ComandoAiuto", comando.getNome(),"comandoAiuto has failed");
	}
	
	@Test
	void testcomandoFine() {
		comando = factory.costruisciComando("fine");
		assertEquals("ComandoFine", comando.getNome(),"comandoFine has failed");
	}
	
	@Test
	void testcomandoGuarda() {
		comando = factory.costruisciComando("guarda");
		assertEquals("ComandoGuarda", comando.getNome(),"comandoGuarda has failed");
	}
	
	@Test
	void testComandoNonValido() {
		comando = factory.costruisciComando("salta");
		assertEquals("ComandoNonValido", comando.getNome());
	}
	
	@Test
	void testcomandoPosa() {
		comando = factory.costruisciComando("posa osso");
		assertEquals("ComandoPosa", comando.getNome(),"comandoPosa has failed");
	}
	
	@Test
	void testcomandoPosaParametro() {
		comando = factory.costruisciComando("posa osso");
		assertEquals("osso", comando.getParametro(),"comandoPosaParametro has failed");
	}
	
	@Test
	void testcomandoPrendi() {
		comando = factory.costruisciComando("prendi spada");
		assertEquals("ComandoPrendi", comando.getNome(),"comandoPrendi has failed");
	}
	
	@Test
	void testcomandoPrendiParametro() {
		comando = factory.costruisciComando("prendi spada");
		assertEquals("spada", comando.getParametro(),"comandoPrendiParametro has failed");
	}
	
	@Test
	void testcomandoVai() {
		comando = factory.costruisciComando("vai sud");
		assertEquals("ComandoVai", comando.getNome(),"comandoVai has failed");
	}
	
	@Test
	void testcomandoVaiParametro() {
		comando = factory.costruisciComando("vai sud");
		assertEquals("sud", comando.getParametro(),"comandoVaiParametro has failed");
	}

}
