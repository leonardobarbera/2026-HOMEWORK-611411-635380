package it.uniroma3.diadia.personaggi;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.ambienti.*;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class Strega extends AbstractPersonaggio {
	
	private static final String MESSAGGIO_STREGA_SALUTATA = 
			"Grazie per il saluto sei gentile! Per simpatia ti mando in una stanza ricca di attrezzi!";
	
	private static final String MESSAGGIO_STREGA_NON_SALUTATA = 
			"Che maleducazione neanche un saluto! Per punitrti ti mando in una stanza povera di attrezzi!";

	
	public Strega(String nome, String presentazione) {
		super(nome, presentazione);
	}
	
	@Override
	public String agisci(Partita partita) {
		Stanza stanzaCorrente = partita.getStanzaCorrente();
		Stanza prossimaStanza;
		String messaggio;
		
		if(this.haSalutato()) {
			prossimaStanza = this.getStanzaAdiacenteConPiuAttrezzi(stanzaCorrente);
			messaggio = MESSAGGIO_STREGA_SALUTATA;
		}
		else {
			prossimaStanza = this.getStanzaAdiacenteConMenoAttrezzi(stanzaCorrente);
			messaggio = MESSAGGIO_STREGA_NON_SALUTATA;
		}
		
		partita.setStanzaCorrente(prossimaStanza);
		
		return messaggio;
	}
	
	private Stanza getStanzaAdiacenteConPiuAttrezzi(Stanza stanza) {
		Stanza stanzaConPiuAttrezzi = null;
		
		for(Direzione direzione : stanza.getDirezioni()) {
			Stanza stanzaAdiacente = stanza.getStanzaAdiacente(direzione);
			if (stanzaConPiuAttrezzi == null || stanzaAdiacente.getAttrezzi().size() > stanzaConPiuAttrezzi.getAttrezzi().size()) {
				stanzaConPiuAttrezzi = stanzaAdiacente;
			} 	
		}
		return stanzaConPiuAttrezzi;
	}
	
	private Stanza getStanzaAdiacenteConMenoAttrezzi(Stanza stanza) {
		Stanza stanzaConMenoAttrezzi = null;
		
		for(Direzione direzione : stanza.getDirezioni()) {
			Stanza stanzaAdiacente = stanza.getStanzaAdiacente(direzione);
			if (stanzaConMenoAttrezzi == null || stanzaAdiacente.getAttrezzi().size() < stanzaConMenoAttrezzi.getAttrezzi().size()) {
				stanzaConMenoAttrezzi = stanzaAdiacente;
			} 	
		}
		return stanzaConMenoAttrezzi;
	}
	
	@Override 
	public String riceviRegalo(Attrezzo attrezzo, Partita partita) {
		return "Grazie per il regalo...lo terrò con cura!";

	}

}
