package it.uniroma3.diadia;

import java.io.*;
import java.util.*;

import it.uniroma3.diadia.ambienti.*;
import it.uniroma3.diadia.attrezzi.Attrezzo;
import it.uniroma3.diadia.personaggi.*;

public class CaricatoreLabirinto {

	private static final String STANZE_MARKER = "Stanze:";
	private static final String STANZA_INIZIALE_MARKER = "Inizio:";
	private static final String STANZA_VINCENTE_MARKER = "Vincente:";
	private static final String ATTREZZI_MARKER = "Attrezzi:";
	private static final String USCITE_MARKER = "Uscite:";
	private static final String STANZE_BUIE_MARKER = "StanzeBuie:";
	private static final String STANZE_BLOCCATE_MARKER = "StanzeBloccate:";
	private static final String STANZE_MAGICHE_MARKER = "StanzeMagiche:";
	private static final String PERSONAGGI_MARKER = "Personaggi:";

	private LineNumberReader reader;
	private Labirinto.LabirintoBuilder builder;

	public CaricatoreLabirinto(String nomeFile) throws FileNotFoundException {
		this(new FileReader(nomeFile));
	}

	public CaricatoreLabirinto(Reader reader) {
		this.reader = new LineNumberReader(reader);
		this.builder = Labirinto.newBuilder();
	}

	public void carica() throws FormatoFileNonValidoException {
		try {
			this.leggiECreaStanze();
			this.leggiECreaStanzeBuie();
			this.leggiECreaStanzeBloccate();
			this.leggiECreaStanzeMagiche();
			this.leggiInizialeEVincente();
			this.leggiECollocaAttrezzi();
			this.leggiEImpostaUscite();
			this.leggiECollocaPersonaggi();
		} finally {
			try {
				this.reader.close();
			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}
	}

	public Labirinto getLabirinto() {
		return this.builder.getLabirinto();
	}

	private String leggiRigaCheCominciaPer(String marker) throws FormatoFileNonValidoException {
		try {
			String riga = this.reader.readLine();

			check(riga != null, "era attesa una riga che cominciasse per " + marker);
			check(riga.startsWith(marker), "era attesa una riga che cominciasse per " + marker);

			return riga.substring(marker.length()).trim();
		} catch (IOException e) {
			throw new FormatoFileNonValidoException(e.getMessage());
		}
	}

	private void leggiECreaStanze() throws FormatoFileNonValidoException {
		String nomiStanze = this.leggiRigaCheCominciaPer(STANZE_MARKER);

		for (String nomeStanza : separaStringheAlleVirgole(nomiStanze)) {
			this.builder.addStanza(nomeStanza);
		}
	}

	private void leggiInizialeEVincente() throws FormatoFileNonValidoException {
		String nomeStanzaIniziale = this.leggiRigaCheCominciaPer(STANZA_INIZIALE_MARKER);
		check(this.isStanzaValida(nomeStanzaIniziale), nomeStanzaIniziale + " non definita");
		this.builder.addStanzaIniziale(nomeStanzaIniziale);

		String nomeStanzaVincente = this.leggiRigaCheCominciaPer(STANZA_VINCENTE_MARKER);
		check(this.isStanzaValida(nomeStanzaVincente), nomeStanzaVincente + " non definita");
		this.builder.addStanzaVincente(nomeStanzaVincente);
	}

	private void leggiECollocaAttrezzi() throws FormatoFileNonValidoException {
		String specificheAttrezzi = this.leggiRigaCheCominciaPer(ATTREZZI_MARKER);

		for (String specificaAttrezzo : separaStringheAlleVirgole(specificheAttrezzi)) {
			String nomeAttrezzo;
			String pesoAttrezzo;
			String nomeStanza;

			try (Scanner scannerLinea = new Scanner(specificaAttrezzo)) {
				check(scannerLinea.hasNext(), msgTerminazionePrecoce("il nome di un attrezzo."));
				nomeAttrezzo = scannerLinea.next();

				check(scannerLinea.hasNext(), msgTerminazionePrecoce("il peso dell'attrezzo " + nomeAttrezzo + "."));
				pesoAttrezzo = scannerLinea.next();

				check(scannerLinea.hasNext(), msgTerminazionePrecoce("il nome della stanza in cui collocare l'attrezzo " + nomeAttrezzo + "."));
				nomeStanza = scannerLinea.next();
			}

			this.posaAttrezzo(nomeAttrezzo, pesoAttrezzo, nomeStanza);
		}
	}

	private void posaAttrezzo(String nomeAttrezzo, String pesoAttrezzo, String nomeStanza) throws FormatoFileNonValidoException {
		int peso;

		try {
			peso = Integer.parseInt(pesoAttrezzo);
		} catch (NumberFormatException e) {
			throw new FormatoFileNonValidoException("Peso attrezzo " + nomeAttrezzo + " non valido");
		}

		check(this.isStanzaValida(nomeStanza), "Attrezzo " + nomeAttrezzo + " non collocabile: stanza " + nomeStanza + " inesistente");

		this.builder.addStanza(nomeStanza);
		this.builder.addAttrezzo(nomeAttrezzo, peso);
	}

	private void leggiEImpostaUscite() throws FormatoFileNonValidoException {
		String specificheUscite = this.leggiRigaCheCominciaPer(USCITE_MARKER);

		for (String specificaUscita : separaStringheAlleVirgole(specificheUscite)) {
			String stanzaPartenza;
			String direzione;
			String stanzaDestinazione;

			try (Scanner scannerLinea = new Scanner(specificaUscita)) {
				check(scannerLinea.hasNext(), msgTerminazionePrecoce("la stanza di partenza di una uscita."));
				stanzaPartenza = scannerLinea.next();

				check(scannerLinea.hasNext(), msgTerminazionePrecoce("la direzione di una uscita della stanza " + stanzaPartenza));
				direzione = scannerLinea.next();

				check(scannerLinea.hasNext(), msgTerminazionePrecoce("la destinazione di una uscita della stanza " + stanzaPartenza + " nella direzione " + direzione));
				stanzaDestinazione = scannerLinea.next();
			}

			this.impostaUscita(stanzaPartenza, direzione, stanzaDestinazione);
		}
	}
	
	private void leggiECreaStanzeBuie() throws FormatoFileNonValidoException {
		String specificheStanzeBuie = this.leggiRigaCheCominciaPer(STANZE_BUIE_MARKER);

		for (String specificaStanzaBuia : separaStringheAlleVirgole(specificheStanzeBuie)) {
			if (specificaStanzaBuia.equals("")) {
				return;
			}

			String nomeStanza;
			String nomeAttrezzo;

			try (Scanner scannerLinea = new Scanner(specificaStanzaBuia)) {
				check(scannerLinea.hasNext(), msgTerminazionePrecoce("il nome di una stanza buia."));
				nomeStanza = scannerLinea.next();

				check(scannerLinea.hasNext(), msgTerminazionePrecoce("l'attrezzo che illumina la stanza buia " + nomeStanza + "."));
				nomeAttrezzo = scannerLinea.next();
			}

			this.builder.addStanzaBuia(nomeStanza, nomeAttrezzo);
		}
	}
	
	private void leggiECreaStanzeBloccate() throws FormatoFileNonValidoException {
		String specificheStanzeBloccate = this.leggiRigaCheCominciaPer(STANZE_BLOCCATE_MARKER);

		for (String specificaStanzaBloccata : separaStringheAlleVirgole(specificheStanzeBloccate)) {
			if (specificaStanzaBloccata.equals("")) {
				return;
			}

			String nomeStanza;
			String direzione;
			String nomeAttrezzo;

			try (Scanner scannerLinea = new Scanner(specificaStanzaBloccata)) {
				check(scannerLinea.hasNext(), msgTerminazionePrecoce("il nome di una stanza bloccata."));
				nomeStanza = scannerLinea.next();

				check(scannerLinea.hasNext(), msgTerminazionePrecoce("la direzione bloccata della stanza " + nomeStanza + "."));
				direzione = scannerLinea.next();

				check(scannerLinea.hasNext(), msgTerminazionePrecoce("l'attrezzo necessario per sbloccare la stanza " + nomeStanza + "."));
				nomeAttrezzo = scannerLinea.next();
			}

			this.builder.addStanzaBloccata(nomeStanza, direzione, nomeAttrezzo);
		}
	}
	
	private void leggiECreaStanzeMagiche() throws FormatoFileNonValidoException {
		String specificheStanzeMagiche = this.leggiRigaCheCominciaPer(STANZE_MAGICHE_MARKER);

		for (String specificaStanzaMagica : separaStringheAlleVirgole(specificheStanzeMagiche)) {
			if (specificaStanzaMagica.equals("")) {
				return;
			}

			String nomeStanza;
			String sogliaStringa;
			int soglia;

			try (Scanner scannerLinea = new Scanner(specificaStanzaMagica)) {
				check(scannerLinea.hasNext(), msgTerminazionePrecoce("il nome di una stanza magica."));
				nomeStanza = scannerLinea.next();

				check(scannerLinea.hasNext(), msgTerminazionePrecoce("la soglia della stanza magica " + nomeStanza + "."));
				sogliaStringa = scannerLinea.next();
			}

			try {
				soglia = Integer.parseInt(sogliaStringa);
			} catch (NumberFormatException e) {
				throw new FormatoFileNonValidoException("Soglia stanza magica " + nomeStanza + " non valida");
			}

			this.builder.addStanzaMagica(nomeStanza, soglia);
		}
	}

	private void impostaUscita(String stanzaDa, String direzione, String stanzaA) throws FormatoFileNonValidoException {
		check(this.isStanzaValida(stanzaDa), "Stanza di partenza sconosciuta " + stanzaDa);
		check(this.isStanzaValida(stanzaA), "Stanza di destinazione sconosciuta " + stanzaA);

		this.builder.addAdiacenza(stanzaDa, stanzaA, direzione);
	}

	private List<String> separaStringheAlleVirgole(String string) {
		List<String> result = new LinkedList<>();
		Scanner scanner = new Scanner(string);
		scanner.useDelimiter(",");

		while (scanner.hasNext()) {
			result.add(scanner.next().trim());
		}

		scanner.close();
		return result;
	}
	
	private void leggiECollocaPersonaggi() throws FormatoFileNonValidoException {
		String specifichePersonaggi = this.leggiRigaCheCominciaPer(PERSONAGGI_MARKER);

		for (String specificaPersonaggio : separaStringheAlleVirgole(specifichePersonaggi)) {
			if (specificaPersonaggio.equals("")) {
				return;
			}

			String tipoPersonaggio;
			String nomePersonaggio;
			String nomeStanza;

			try (Scanner scannerLinea = new Scanner(specificaPersonaggio)) {
				check(scannerLinea.hasNext(), msgTerminazionePrecoce("il tipo di un personaggio."));
				tipoPersonaggio = scannerLinea.next();

				check(scannerLinea.hasNext(), msgTerminazionePrecoce("il nome di un personaggio."));
				nomePersonaggio = scannerLinea.next();

				check(scannerLinea.hasNext(), msgTerminazionePrecoce("la stanza del personaggio " + nomePersonaggio + "."));
				nomeStanza = scannerLinea.next();

				check(this.isStanzaValida(nomeStanza), 
						"Personaggio " + nomePersonaggio + " non collocabile: stanza " + nomeStanza + " inesistente");

				AbstractPersonaggio personaggio = null;

				if (tipoPersonaggio.equals("mago")) {
					personaggio = this.creaMago(nomePersonaggio, scannerLinea);
				} else if (tipoPersonaggio.equals("strega")) {
					personaggio = this.creaStrega(nomePersonaggio);
				} else if (tipoPersonaggio.equals("cane")) {
					personaggio = this.creaCane(nomePersonaggio, scannerLinea);
				} else {
					check(false, "Tipo personaggio " + tipoPersonaggio + " non valido");
				}

				this.builder.addPersonaggio(nomeStanza, personaggio);
			}
		}
	}
	
	private Mago creaMago(String nomePersonaggio, Scanner scannerLinea) throws FormatoFileNonValidoException {
		String nomeAttrezzo;
		String pesoAttrezzoStringa;
		int pesoAttrezzo;

		check(scannerLinea.hasNext(), msgTerminazionePrecoce("l'attrezzo del mago " + nomePersonaggio + "."));
		nomeAttrezzo = scannerLinea.next();

		check(scannerLinea.hasNext(), msgTerminazionePrecoce("il peso dell'attrezzo del mago " + nomePersonaggio + "."));
		pesoAttrezzoStringa = scannerLinea.next();

		try {
			pesoAttrezzo = Integer.parseInt(pesoAttrezzoStringa);
		} catch (NumberFormatException e) {
			throw new FormatoFileNonValidoException("Peso attrezzo del mago " + nomePersonaggio + " non valido");
		}

		Attrezzo attrezzo = new Attrezzo(nomeAttrezzo, pesoAttrezzo);

		return new Mago(nomePersonaggio, "Sono un mago.", attrezzo);
	}
	
	private Cane creaCane(String nomePersonaggio, Scanner scannerLinea) throws FormatoFileNonValidoException {
		String ciboPreferito;
		String nomeAttrezzo;
		String pesoAttrezzoStringa;
		int pesoAttrezzo;

		check(scannerLinea.hasNext(), msgTerminazionePrecoce("il cibo preferito del cane " + nomePersonaggio + "."));
		ciboPreferito = scannerLinea.next();

		check(scannerLinea.hasNext(), msgTerminazionePrecoce("l'attrezzo lasciato dal cane " + nomePersonaggio + "."));
		nomeAttrezzo = scannerLinea.next();

		check(scannerLinea.hasNext(), msgTerminazionePrecoce("il peso dell'attrezzo lasciato dal cane " + nomePersonaggio + "."));
		pesoAttrezzoStringa = scannerLinea.next();

		try {
			pesoAttrezzo = Integer.parseInt(pesoAttrezzoStringa);
		} catch (NumberFormatException e) {
			throw new FormatoFileNonValidoException("Peso attrezzo del cane " + nomePersonaggio + " non valido");
		}

		Attrezzo attrezzoLasciato = new Attrezzo(nomeAttrezzo, pesoAttrezzo);

		return new Cane(nomePersonaggio, "Sono un cane.", ciboPreferito, attrezzoLasciato);
	}
	
	private Strega creaStrega(String nomePersonaggio) {
		return new Strega(nomePersonaggio, "Sono una strega.");
	}

	private boolean isStanzaValida(String nomeStanza) {
		return this.builder.getListaStanze().containsKey(nomeStanza);
	}

	private String msgTerminazionePrecoce(String msg) {
		return "Terminazione precoce del file prima di leggere " + msg;
	}

	private void check(boolean condizioneCheDeveEsseraVera, String messaggioErrore) throws FormatoFileNonValidoException {
		if (!condizioneCheDeveEsseraVera) {
			throw new FormatoFileNonValidoException(
					"Formato file non valido [" + this.reader.getLineNumber() + "] " + messaggioErrore);
		}
	}
	
	public Stanza getStanzaIniziale() {
		return this.builder.getLabirinto().getStanzaIniziale();
	}

	public Stanza getStanzaVincente() {
		return this.builder.getLabirinto().getStanzaVincente();
	}
}