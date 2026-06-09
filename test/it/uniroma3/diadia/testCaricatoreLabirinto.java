package it.uniroma3.diadia;

import static org.junit.jupiter.api.Assertions.*;

import java.io.StringReader;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.ambienti.Direzione;
import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.attrezzi.Attrezzo;

class testCaricatoreLabirinto {

	private String specificaMonolocale;
	private String specificaBilocale;
	private String specificaTrilocale;

	@BeforeEach
	void setUp() throws Exception {
		this.specificaMonolocale =
				"Stanze: N10\n" +
				"StanzeBuie:\n" +
				"StanzeBloccate:\n" +
				"StanzeMagiche:\n" +
				"Inizio: N10\n" +
				"Vincente: N10\n" +
				"Attrezzi:\n" +
				"Uscite:\n" +
				"Personaggi:\n";

		this.specificaBilocale =
				"Stanze: N10, Biblioteca\n" +
				"StanzeBuie:\n" +
				"StanzeBloccate:\n" +
				"StanzeMagiche:\n" +
				"Inizio: N10\n" +
				"Vincente: Biblioteca\n" +
				"Attrezzi: Osso 5 N10\n" +
				"Uscite: N10 nord Biblioteca, Biblioteca sud N10\n" +
				"Personaggi:\n";

		this.specificaTrilocale =
				"Stanze: N10, Biblioteca, Laboratorio\n" +
				"StanzeBuie:\n" +
				"StanzeBloccate:\n" +
				"StanzeMagiche:\n" +
				"Inizio: N10\n" +
				"Vincente: Biblioteca\n" +
				"Attrezzi: Osso 5 N10, Martello 3 Laboratorio\n" +
				"Uscite: N10 nord Biblioteca, N10 est Laboratorio\n" +
				"Personaggi:\n";
	}
	
	private CaricatoreLabirinto creaCaricatore(String specifica) {
		return new CaricatoreLabirinto(new StringReader(specifica));
	}
	
	private void assertFormatoNonValido(String specifica, String messaggioErrore) {
		CaricatoreLabirinto caricatore = creaCaricatore(specifica);

		try {
			caricatore.carica();
			fail(messaggioErrore);
		} catch (FormatoFileNonValidoException e) {
			assertTrue(true);
		}
	}

	@Test
	void testCaricaLabirintoMonolocaleStanzaIniziale() throws Exception {
		CaricatoreLabirinto caricatore = creaCaricatore(this.specificaMonolocale);

		caricatore.carica();

		assertEquals("N10", caricatore.getStanzaIniziale().getNome(),
				"testCaricaLabirintoMonolocaleStanzaIniziale has failed");
	}

	@Test
	void testCaricaLabirintoMonolocaleStanzaVincente() throws Exception {
		CaricatoreLabirinto caricatore = creaCaricatore(this.specificaMonolocale);

		caricatore.carica();

		assertEquals("N10", caricatore.getStanzaVincente().getNome(),
				"testCaricaLabirintoMonolocaleStanzaVincente has failed");
	}
	
	@Test
	void testCaricaLabirintoBilocaleStanzaIniziale() throws Exception {
		CaricatoreLabirinto caricatore = creaCaricatore(this.specificaBilocale);

		caricatore.carica();

		assertEquals("N10", caricatore.getStanzaIniziale().getNome(),
				"testCaricaLabirintoBilocaleStanzaIniziale has failed");
	}

	@Test
	void testCaricaLabirintoBilocaleStanzaVincente() throws Exception {
		CaricatoreLabirinto caricatore = creaCaricatore(this.specificaBilocale);

		caricatore.carica();

		assertEquals("Biblioteca", caricatore.getStanzaVincente().getNome(),
				"testCaricaLabirintoBilocaleStanzaVincente has failed");
	}
	
	@Test
	void testCaricaLabirintoBilocaleUscitaNord() throws Exception {
		CaricatoreLabirinto caricatore = creaCaricatore(this.specificaBilocale);

		caricatore.carica();

		Stanza n10 = caricatore.getStanzaIniziale();
		Stanza biblioteca = caricatore.getStanzaVincente();

		assertEquals(biblioteca, n10.getStanzaAdiacente(Direzione.NORD),
				"testCaricaLabirintoBilocaleUscitaNord has failed");
	}
	
	@Test
	void testCaricaLabirintoBilocaleAttrezzoPresente() throws Exception {
		CaricatoreLabirinto caricatore = creaCaricatore(this.specificaBilocale);
		
		caricatore.carica();
		
		Stanza n10 = caricatore.getStanzaIniziale();
		
		assertNotNull(n10.getAttrezzo("Osso"),
				"testCaricaLabirintoBilocaleAttrezzoPresente has failed");
	}
	
	@Test
	void testCaricaLabirintoBilocalePesoAttrezzo() throws Exception {
		CaricatoreLabirinto caricatore = creaCaricatore(this.specificaBilocale);

		caricatore.carica();

		Stanza n10 = caricatore.getStanzaIniziale();
		Attrezzo osso = n10.getAttrezzo("Osso");

		assertEquals(5, osso.getPeso(),
				"testCaricaLabirintoBilocalePesoAttrezzo has failed");
	}
	
	@Test
	void testCaricaLabirintoTrilocaleUscitaEst() throws Exception {
		CaricatoreLabirinto caricatore = creaCaricatore(this.specificaTrilocale);

		caricatore.carica();

		Stanza n10 = caricatore.getStanzaIniziale();

		assertEquals("Laboratorio", n10.getStanzaAdiacente(Direzione.EST).getNome(),
				"testCaricaLabirintoTrilocaleUscitaEst has failed");
	}
	
	@Test
	void testCaricaLabirintoTrilocaleAttrezzoInStanzaIniziale() throws Exception {
		CaricatoreLabirinto caricatore = creaCaricatore(this.specificaTrilocale);

		caricatore.carica();

		Stanza n10 = caricatore.getStanzaIniziale();

		assertNotNull(n10.getAttrezzo("Osso"),
				"testCaricaLabirintoTrilocaleAttrezzoInStanzaIniziale has failed");
	}
	
	@Test
	void testPesoAttrezzoNonValido() {
		String specifica =
				"Stanze: N10\n" +
				"StanzeBuie:\n" +
				"StanzeBloccate:\n" +
				"StanzeMagiche:\n" +
				"Inizio: N10\n" +
				"Vincente: N10\n" +
				"Attrezzi: Osso pesante N10\n" +
				"Uscite:\n" +
				"Personaggi:\n";

		assertFormatoNonValido(specifica, "testPesoAttrezzoNonValido has failed");
	}
	
	@Test
	void testAttrezzoSenzaPeso() {
		String specifica =
				"Stanze: N10\n" +
				"StanzeBuie:\n" +
				"StanzeBloccate:\n" +
				"StanzeMagiche:\n" +
				"Inizio: N10\n" +
				"Vincente: N10\n" +
				"Attrezzi: Osso\n" +
				"Uscite:\n" +
				"Personaggi:\n";

		assertFormatoNonValido(specifica, "testAttrezzoSenzaPeso has failed");
	}
	
	@Test
	void testMancaRigaStanze() {
		String specifica =
				"StanzeBuie:\n" +
				"StanzeBloccate:\n" +
				"StanzeMagiche:\n" +
				"Inizio: N10\n" +
				"Vincente: N10\n" +
				"Attrezzi:\n" +
				"Uscite:\n" +
				"Personaggi:\n";

		assertFormatoNonValido(specifica, "testMancaRigaStanze has failed");
	}
	
	@Test
	void testAttrezzoSenzaStanza() {
		String specifica =
				"Stanze: N10\n" +
				"StanzeBuie:\n" +
				"StanzeBloccate:\n" +
				"StanzeMagiche:\n" +
				"Inizio: N10\n" +
				"Vincente: N10\n" +
				"Attrezzi: Osso 5\n" +
				"Uscite:\n" +
				"Personaggi:\n";

		assertFormatoNonValido(specifica, "testAttrezzoSenzaStanza has failed");
	}
	
	@Test
	void testUscitaSenzaDirezione() {
		String specifica =
				"Stanze: N10, Biblioteca\n" +
				"StanzeBuie:\n" +
				"StanzeBloccate:\n" +
				"StanzeMagiche:\n" +
				"Inizio: N10\n" +
				"Vincente: Biblioteca\n" +
				"Attrezzi:\n" +
				"Uscite: N10\n" +
				"Personaggi:\n";

		assertFormatoNonValido(specifica, "testUscitaSenzaDirezione has failed");
	}
	
	@Test
	void testUscitaSenzaDestinazione() {
		String specifica =
				"Stanze: N10, Biblioteca\n" +
				"StanzeBuie:\n" +
				"StanzeBloccate:\n" +
				"StanzeMagiche:\n" +
				"Inizio: N10\n" +
				"Vincente: Biblioteca\n" +
				"Attrezzi:\n" +
				"Uscite: N10 nord\n" +
				"Personaggi:\n";

		assertFormatoNonValido(specifica, "testUscitaSenzaDestinazione has failed");
	}
	
	@Test
	void testCaricaPiuAttrezziInStanzeDiverse() throws Exception {
		String specifica =
				"Stanze: N10, Biblioteca, Laboratorio\n" +
				"StanzeBuie:\n" +
				"StanzeBloccate:\n" +
				"StanzeMagiche:\n" +
				"Inizio: N10\n" +
				"Vincente: Biblioteca\n" +
				"Attrezzi: Osso 5 N10, Martello 3 Laboratorio\n" +
				"Uscite: N10 nord Biblioteca, N10 est Laboratorio\n" +
				"Personaggi:\n";

		CaricatoreLabirinto caricatore = creaCaricatore(specifica);

		caricatore.carica();

		Stanza n10 = caricatore.getStanzaIniziale();
		Stanza laboratorio = n10.getStanzaAdiacente(Direzione.EST);

		assertNotNull(n10.getAttrezzo("Osso"),
				"testCaricaPiuAttrezziInStanzeDiverse has failed");

		assertNotNull(laboratorio.getAttrezzo("Martello"),
				"testCaricaPiuAttrezziInStanzeDiverse has failed");
	}
	
	@Test
	void testCaricaStanzaBuia() throws Exception {
		String specifica =
				"Stanze: N10, Biblioteca\n" +
				"StanzeBuie: Cantina lanterna\n" +
				"StanzeBloccate:\n" +
				"StanzeMagiche:\n" +
				"Inizio: N10\n" +
				"Vincente: Biblioteca\n" +
				"Attrezzi: lanterna 3 N10\n" +
				"Uscite: N10 est Cantina\n" +
				"Personaggi:\n";

		CaricatoreLabirinto caricatore = creaCaricatore(specifica);

		caricatore.carica();

		Stanza n10 = caricatore.getStanzaIniziale();
		Stanza cantina = n10.getStanzaAdiacente(Direzione.EST);

		assertEquals("Cantina", cantina.getNome(),
				"testCaricaStanzaBuia has failed");
	}
	
	@Test
	void testCaricaStanzaBloccata() throws Exception {
		String specifica =
				"Stanze: N10, Biblioteca\n" +
				"StanzeBuie:\n" +
				"StanzeBloccate: Aula nord chiave\n" +
				"StanzeMagiche:\n" +
				"Inizio: N10\n" +
				"Vincente: Biblioteca\n" +
				"Attrezzi: chiave 1 N10\n" +
				"Uscite: N10 est Aula\n" +
				"Personaggi:\n";

		CaricatoreLabirinto caricatore = creaCaricatore(specifica);

		caricatore.carica();

		Stanza n10 = caricatore.getStanzaIniziale();
		Stanza aula = n10.getStanzaAdiacente(Direzione.EST);

		assertEquals("Aula", aula.getNome(),
				"testCaricaStanzaBloccata has failed");
	}
	
	@Test
	void testCaricaStanzaMagica() throws Exception {
		String specifica =
				"Stanze: N10, Biblioteca\n" +
				"StanzeBuie:\n" +
				"StanzeBloccate:\n" +
				"StanzeMagiche: Laboratorio 3\n" +
				"Inizio: N10\n" +
				"Vincente: Biblioteca\n" +
				"Attrezzi:\n" +
				"Uscite: N10 est Laboratorio\n" +
				"Personaggi:\n";

		CaricatoreLabirinto caricatore = creaCaricatore(specifica);

		caricatore.carica();

		Stanza n10 = caricatore.getStanzaIniziale();
		Stanza laboratorio = n10.getStanzaAdiacente(Direzione.EST);

		assertEquals("Laboratorio", laboratorio.getNome(),
				"testCaricaStanzaMagica has failed");
	}

	@Test
	void testCaricaMagoInLaboratorio() throws Exception {
		String specifica =
				"Stanze: N10, Biblioteca, Laboratorio\n" +
				"StanzeBuie:\n" +
				"StanzeBloccate:\n" +
				"StanzeMagiche:\n" +
				"Inizio: N10\n" +
				"Vincente: Biblioteca\n" +
				"Attrezzi:\n" +
				"Uscite: N10 est Laboratorio\n" +
				"Personaggi: mago Merlino Laboratorio bacchetta 2\n";

		CaricatoreLabirinto caricatore = creaCaricatore(specifica);

		caricatore.carica();

		Stanza laboratorio = caricatore.getStanzaIniziale().getStanzaAdiacente(Direzione.EST);

		assertNotNull(laboratorio.getPersonaggio(),
				"testCaricaMagoInLaboratorio has failed");
	}

	@Test
	void testCaricaStregaInBiblioteca() throws Exception {
		String specifica =
				"Stanze: N10, Biblioteca\n" +
				"StanzeBuie:\n" +
				"StanzeBloccate:\n" +
				"StanzeMagiche:\n" +
				"Inizio: N10\n" +
				"Vincente: Biblioteca\n" +
				"Attrezzi:\n" +
				"Uscite: N10 nord Biblioteca\n" +
				"Personaggi: strega Amelia Biblioteca\n";

		CaricatoreLabirinto caricatore = creaCaricatore(specifica);

		caricatore.carica();

		Stanza biblioteca = caricatore.getStanzaIniziale().getStanzaAdiacente(Direzione.NORD);

		assertNotNull(biblioteca.getPersonaggio(),
				"testCaricaStregaInBiblioteca has failed");
	}

	@Test
	void testCaricaCaneInN10() throws Exception {
		String specifica =
				"Stanze: N10, Biblioteca\n" +
				"StanzeBuie:\n" +
				"StanzeBloccate:\n" +
				"StanzeMagiche:\n" +
				"Inizio: N10\n" +
				"Vincente: Biblioteca\n" +
				"Attrezzi: osso 1 N10\n" +
				"Uscite: N10 nord Biblioteca\n" +
				"Personaggi: cane Fido N10 osso chiave 1\n";

		CaricatoreLabirinto caricatore = creaCaricatore(specifica);

		caricatore.carica();

		Stanza n10 = caricatore.getStanzaIniziale();

		assertNotNull(n10.getPersonaggio(),
				"testCaricaCaneInN10 has failed");
	}
}