package it.uniroma3.diadia.ambienti;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.attrezzi.Attrezzo;

class testStanzaBloccata {
	private StanzaBloccata camera;
	private Stanza cucina;
	private Stanza salone;
	private Attrezzo chiave;

	@BeforeEach
	void setUp() throws Exception {
		camera = new StanzaBloccata("camera", "nord", "chiave");
		cucina = new Stanza("cucina");
		salone = new Stanza("salone");
		camera.impostaStanzaAdiacente(Direzione.NORD, cucina);
		camera.impostaStanzaAdiacente(Direzione.SUD, salone);
		chiave = new Attrezzo("chiave", 4);
		
	}

	@Test
	void teststanzaBloccataDirezioneChiusa() {
		assertEquals(camera, camera.getStanzaAdiacente(Direzione.NORD),"stanzaBloccataDirezioneChiusa has failed");
		}
	
	@Test
	void teststanzaBloccataDirezioneAperta() {
		camera.addAttrezzo(chiave);
		assertEquals(cucina, camera.getStanzaAdiacente(Direzione.NORD),"stanzaBloccataDirezioneAperta has failed");
		}
	
	@Test
	void teststanzaBloccataAltraDirezione() {
		assertEquals(salone, camera.getStanzaAdiacente(Direzione.SUD),"stanzaBloccataAltraDirezione has failed");
		}
	
	@Test
	void teststanzaBloccataAltroAttrezzo() {
		Attrezzo clava = new Attrezzo("clava", 5);
		camera.addAttrezzo(clava);
		assertEquals(camera, camera.getStanzaAdiacente(Direzione.NORD),"stanzaBloccataAltroAttrezzo has failed");
		}
	
	@Test
	void teststanzaBloccataDirezioneNull() {
		assertEquals(this.camera,this.camera.getStanzaAdiacente(null),"stanzaBloccataDirezioneNull has failed");
	}
	
	@Test
	void testgetDescrizione() {
		String descrizione = this.camera.getDescrizione();

	    assertTrue(descrizione.toLowerCase().contains("nord"),"getDescrizione has failed");
	    assertTrue(descrizione.contains("chiave"),"getDescrizione has failed");
	}
	
	@Test
	void teststanzaBloccataDopoRimozioneAttrezzo() {
	    camera.addAttrezzo(chiave);
	    
	    assertEquals(cucina,camera.getStanzaAdiacente(Direzione.NORD));
	   
	    camera.removeAttrezzo(chiave);
	    assertEquals(camera, camera.getStanzaAdiacente(Direzione.NORD),"StanzaBloccataDopoRimozioneAttrezzo has failed");
	}
}