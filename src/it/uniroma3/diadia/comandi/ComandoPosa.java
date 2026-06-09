package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class ComandoPosa extends AbstractComando {

    @Override
    public void esegui(Partita partita) {
        if (this.getParametro() == null) {
            System.out.println("Che attrezzo vuoi posare?");
            return;
        }

        Attrezzo attrezzo = partita.getGiocatore().getBorsa().getAttrezzo(this.getParametro());

        if (attrezzo == null) {
            System.out.println("Non hai questo attrezzo nella borsa");
            return;
        }

        partita.getGiocatore().getBorsa().removeAttrezzo(this.getParametro());
        partita.getStanzaCorrente().addAttrezzo(attrezzo);

        System.out.println("Hai posato: " + attrezzo.getNome());
    }

  
}		