package it.uniroma3.diadia.comandi;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.Partita;

class testAbstractComando {

    private class ComandoDiTest extends AbstractComando {

        @Override
        public void esegui(Partita partita) {
        }

        @Override
        public String getNome() {
            return "ComandoDiTest";
        }
    }

    @Test
    void testParametroInizialmenteNull() {
        Comando comando = new ComandoDiTest();

        assertNull(comando.getParametro(),
                "testParametroInizialmenteNull has failed");
    }

    @Test
    void testSetParametro() {
        Comando comando = new ComandoDiTest();

        comando.setParametro("nord");

        assertEquals("nord", comando.getParametro(),
                "testSetParametro has failed");
    }

    @Test
    void testSetParametroSovrascriveParametroPrecedente() {
        Comando comando = new ComandoDiTest();

        comando.setParametro("nord");
        comando.setParametro("sud");

        assertEquals("sud", comando.getParametro(),
                "testSetParametroSovrascriveParametroPrecedente has failed");
    }
}