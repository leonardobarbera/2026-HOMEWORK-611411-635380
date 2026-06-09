package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.ambienti.Direzione;
import it.uniroma3.diadia.ambienti.Stanza;

public class ComandoVai extends AbstractComando {

    @Override
    public void esegui(Partita partita) {
     

        if (this.getParametro()== null) {
            System.out.println("Dove vuoi andare? Devi specificare una direzione");
            return;
        }

       Direzione direzione = Direzione.daStringa(this.getParametro());

        if (direzione== null) {
            System.out.println("Direzione inesistente");
            return;
        }

        Stanza stanzaAdiacente = partita.getStanzaCorrente().getStanzaAdiacente(direzione);
        
        if(stanzaAdiacente == null) {
        	System.out.println("Direzione inesistente");
			return;
        }
        if(stanzaAdiacente.equals(partita.getStanzaCorrente())) {
        	System.out.println("Non puoi andare in quella direzione");
			return;
        }
        
        partita.setStanzaCorrente(stanzaAdiacente);
        partita.getGiocatore().setCfu(partita.getGiocatore().getCfu() - 1);
        
        System.out.println(partita.getStanzaCorrente().getDescrizione());
    }

    
}