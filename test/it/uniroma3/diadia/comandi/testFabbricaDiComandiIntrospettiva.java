package it.uniroma3.diadia.comandi;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class testFabbricaDiComandiIntrospettiva {

	 private FabbricaDiComandiIntrospettiva fabbrica;

	    @BeforeEach
	    void setUp() {
	        this.fabbrica = new FabbricaDiComandiIntrospettiva();
	    }

	    @Test
	    void testCostruisciComandoVai() {
	        Comando comando = this.fabbrica.costruisciComando("vai nord");

	        assertTrue(comando instanceof ComandoVai,
	                "testCostruisciComandoVai has failed");
	        assertEquals("nord", comando.getParametro(),
	                "testCostruisciComandoVaiParametro has failed");
	    }
	    @Test
	    void testCostruisciComandoFine() {
	        Comando comando = this.fabbrica.costruisciComando("fine");

	        assertTrue(comando instanceof ComandoFine,
	                "testCostruisciComandoFine has failed");
	        assertNull(comando.getParametro(),
	                "testCostruisciComandoFineParametroNull has failed");
	    }

	    @Test
	    void testCostruisciComandoNonValido() {
	        Comando comando = this.fabbrica.costruisciComando("vola nord");

	        assertTrue(comando instanceof ComandoNonValido,
	                "testCostruisciComandoNonValido has failed");
	    }

	    @Test
	    void testCostruisciComandoConStringaVuota() {
	        Comando comando = this.fabbrica.costruisciComando("");

	        assertTrue(comando instanceof ComandoNonValido,
	                "testCostruisciComandoConStringaVuota has failed");
	    }

	    @Test
	    void testCostruisciComandoNull() {
	        Comando comando = this.fabbrica.costruisciComando(null);

	        assertTrue(comando instanceof ComandoNonValido,
	                "testCostruisciComandoNull has failed");
	    }

	    @Test
	    void testCostruisciComandoSoloSpazi() {
	        Comando comando = this.fabbrica.costruisciComando("     ");

	        assertTrue(comando instanceof ComandoNonValido,
	                "testCostruisciComandoSoloSpazi has failed");
	    }

	    @Test
	    void testCostruisciComandoPrendiConParametro() {
	        Comando comando = this.fabbrica.costruisciComando("prendi chiave");

	        assertTrue(comando instanceof ComandoPrendi,
	                "testCostruisciComandoPrendiConParametro has failed");
	        assertEquals("chiave", comando.getParametro(),
	                "testCostruisciComandoPrendiParametro has failed");
	    }

	    @Test
	    void testCostruisciComandoPosaConParametro() {
	        Comando comando = this.fabbrica.costruisciComando("posa spada");

	        assertTrue(comando instanceof ComandoPosa,
	                "testCostruisciComandoPosaConParametro has failed");
	        assertEquals("spada", comando.getParametro(),
	                "testCostruisciComandoPosaParametro has failed");
	    }
	    
	    @Test
	    void testCostruisciComandoRegalaConParametro() {
	        Comando comando = this.fabbrica.costruisciComando("regala osso");

	        assertTrue(comando instanceof ComandoRegala,
	                "testCostruisciComandoRegalaConParametro has failed");
	        assertEquals("osso", comando.getParametro(),
	                "testCostruisciComandoRegalaParametro has failed");
	    }
	    
	    

}
