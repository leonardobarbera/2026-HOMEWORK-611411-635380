package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.attrezzi.Attrezzo;
import it.uniroma3.diadia.personaggi.AbstractPersonaggio;

public class ComandoRegala extends AbstractComando {

    @Override
    public void esegui(Partita partita) {
        if (this.getParametro() == null) {
            System.out.println("Che cosa vuoi regalare?");
            return;
        }
        
        Attrezzo attrezzo = partita.getGiocatore().getBorsa().getAttrezzo(this.getParametro());
        AbstractPersonaggio personaggio = partita.getStanzaCorrente().getPersonaggio();
        
        if(attrezzo == null) {
        	System.out.println("Non hai questo attrezzo nella borsa.");
            return;
        }
        
        partita.getGiocatore().getBorsa().removeAttrezzo(this.getParametro());
        String messaggio = personaggio.riceviRegalo(attrezzo,partita);

        System.out.println(messaggio);
    }

    
}