package it.uniroma3.diadia.ambienti;

import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;

import it.uniroma3.diadia.CaricatoreLabirinto;
import it.uniroma3.diadia.FormatoFileNonValidoException;
import it.uniroma3.diadia.attrezzi.Attrezzo;
import it.uniroma3.diadia.personaggi.AbstractPersonaggio;

public class Labirinto {
	
	private Stanza entrata;
	private Stanza uscita;
	
	private Labirinto() {
	}
	
	public Labirinto(String nomeFile) throws FileNotFoundException, FormatoFileNonValidoException {
		CaricatoreLabirinto caricatore = new CaricatoreLabirinto(nomeFile);
		caricatore.carica();

		this.entrata = caricatore.getStanzaIniziale();
		this.uscita = caricatore.getStanzaVincente();
	}

	public static LabirintoBuilder newBuilder() {
		return new LabirintoBuilder();
	}
	
	public Stanza getStanzaIniziale() {
		return this.entrata;
	}

	public Stanza getStanzaVincente() {
		return this.uscita;
	}
	
	public void setStanzaIniziale(Stanza entrata) {
		this.entrata = entrata;
	}
	
	public void setStanzaVincente(Stanza uscita) {
		this.uscita = uscita;
	}

	public static class LabirintoBuilder {
		
		private Map<String, Stanza> stanze;
		private Stanza stanzaAttuale;
		private Stanza entrata;
		private Stanza uscita;

		private LabirintoBuilder() {
			this.stanze = new HashMap<>();
			this.stanzaAttuale = null;
			this.entrata = null;
			this.uscita = null;
		}

		public LabirintoBuilder addStanza(String nome) {
			Stanza stanza = this.stanze.get(nome);

			if (stanza == null) {
				stanza = new Stanza(nome);
				this.stanze.put(nome, stanza);
			}

			this.stanzaAttuale = stanza;
			return this;
		}

		public LabirintoBuilder addStanzaIniziale(String nome) {
			Stanza stanza = this.stanze.get(nome);

			if (stanza == null) {
				stanza = new Stanza(nome);
				this.stanze.put(nome, stanza);
			}

			this.stanzaAttuale = stanza;
			this.entrata = stanza;

			return this;
		}

		public LabirintoBuilder addStanzaVincente(String nome) {
			Stanza stanza = this.stanze.get(nome);

			if (stanza == null) {
				stanza = new Stanza(nome);
				this.stanze.put(nome, stanza);
			}

			this.stanzaAttuale = stanza;
			this.uscita = stanza;

			return this;
		}

		public LabirintoBuilder addAdiacenza(String stanzaDa, String stanzaA, String direzione) {
			Stanza stanza1 = this.stanze.get(stanzaDa);
			Stanza stanza2 = this.stanze.get(stanzaA);

			Direzione direzioneEnum = Direzione.daStringa(direzione);

			if (stanza1 != null && stanza2 != null && direzioneEnum != null) {
				stanza1.impostaStanzaAdiacente(direzioneEnum, stanza2);
				stanza2.impostaStanzaAdiacente(direzioneEnum.opposta(), stanza1);
			}

			return this;
		}

		public LabirintoBuilder addAttrezzo(String nome, int peso) {
			if (this.stanzaAttuale != null) {
				Attrezzo attrezzo = new Attrezzo(nome, peso);
				this.stanzaAttuale.addAttrezzo(attrezzo);
			}

			return this;
		}

		public Labirinto getLabirinto() {
			Labirinto labirinto = new Labirinto();
			labirinto.setStanzaIniziale(this.entrata);
			labirinto.setStanzaVincente(this.uscita);
			return labirinto;
		}

		public Map<String, Stanza> getListaStanze() {
			return this.stanze;
		}

		public LabirintoBuilder addStanzaMagica(String nome, int soglia) {
			Stanza stanza = new StanzaMagica(nome, soglia);
			this.stanze.put(nome, stanza);
			this.stanzaAttuale = stanza;
			return this;
		}

		public LabirintoBuilder addStanzaBloccata(String nome, String direzione, String nomeAttrezzo) {
			Stanza stanza = new StanzaBloccata(nome, direzione, nomeAttrezzo);
			this.stanze.put(nome, stanza);
			this.stanzaAttuale = stanza;
			return this;
		}

		public LabirintoBuilder addStanzaBuia(String nome, String nomeAttrezzo) {
			Stanza stanza = new StanzaBuia(nome, nomeAttrezzo);
			this.stanze.put(nome, stanza);
			this.stanzaAttuale = stanza;
			return this;
		}

		public LabirintoBuilder addPersonaggio(String nomeStanza, AbstractPersonaggio personaggio) {
			Stanza stanza = this.stanze.get(nomeStanza);

			if (stanza != null) {
				stanza.setPersonaggio(personaggio);
			}

			return this;
		}
	}
}
	
	


