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
		camera.impostaStanzaAdiacente("nord", cucina);
		camera.impostaStanzaAdiacente("sud", salone);
		chiave = new Attrezzo("chiave", 4);
		
	}

	@Test
	void teststanzaBloccataDirezioneChiusa() {
		assertEquals(camera, camera.getStanzaAdiacente("nord"),"stanzaBloccataDirezioneChiusa has failed");
		}
	
	@Test
	void teststanzaBloccataDirezioneAperta() {
		camera.addAttrezzo(chiave);
		assertEquals(cucina, camera.getStanzaAdiacente("nord"),"stanzaBloccataDirezioneAperta has failed");
		}
	
	@Test
	void teststanzaBloccataAltraDirezione() {
		assertEquals(salone, camera.getStanzaAdiacente("sud"),"stanzaBloccataAltraDirezione has failed");
		}
	
	@Test
	void teststanzaBloccataAltroAttrezzo() {
		Attrezzo clava = new Attrezzo("clava", 5);
		camera.addAttrezzo(clava);
		assertEquals(camera, camera.getStanzaAdiacente("nord"),"stanzaBloccataAltroAttrezzo has failed");
		}
}