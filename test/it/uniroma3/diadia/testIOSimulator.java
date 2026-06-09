package it.uniroma3.diadia;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class testIOSimulator {

    private IOSimulator io;

    @BeforeEach
    void setUp() throws Exception {
    	List<String> comandi= new LinkedList<>();
       
    	comandi.add("vai nord");
        comandi.add("prendi chiave");
        comandi.add("fine");
    	
        this.io = new IOSimulator(comandi);
    
    }

    @Test
    void testleggiRigaPrima() {
        assertEquals("vai nord", this.io.leggiRiga(), "leggiRigaPrima has failed");
    }

    @Test
    void testleggiRigaSeconda() {
        this.io.leggiRiga();
        assertEquals("prendi chiave", this.io.leggiRiga(), "leggiRigaSeconda has failed");
    }

    @Test
    void testleggiRigaTerza() {
        this.io.leggiRiga();
        this.io.leggiRiga();
        assertEquals("fine", this.io.leggiRiga(), "leggiRigaTerza has failed");
    }

    @Test
    void testmostraMessaggio() {
        this.io.mostraMessaggio("Benvenuto");
        assertEquals("Benvenuto", this.io.getMessaggioProdotto(0), "mostraMessaggio has failed");
    }

    @Test
    void testnumeroMessaggiProdottiVuoto() {
        assertEquals(0, this.io.getNumeroMessaggiProdotti(), "numeroMessaggiProdottiVuoto has failed");
    }

    @Test
    void testnumeroMessaggiProdottiDopoUno() {
        this.io.mostraMessaggio("Ciao");
        assertEquals(1, this.io.getNumeroMessaggiProdotti(), "numeroMessaggiProdottiDopoUno has failed");
    }

    @Test
    void testnumeroMessaggiProdottiDopoDue() {
        this.io.mostraMessaggio("Ciao");
        this.io.mostraMessaggio("Benvenuto");
        assertEquals(2, this.io.getNumeroMessaggiProdotti(), "numeroMessaggiProdottiDopoDue has failed");
    }
}