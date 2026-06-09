package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class ComandoPrendi extends AbstractComando {

    @Override
    public void esegui(Partita partita) {
        if (this.getParametro() == null) {
            System.out.println("Che attrezzo vuoi prendere?");
            return;
        }

        Attrezzo attrezzo = partita.getStanzaCorrente().getAttrezzo(this.getParametro());

        if (attrezzo == null) {
            System.out.println("Attrezzo non presente nella stanza");
            return;
        }

        boolean aggiunto = partita.getGiocatore().getBorsa().addAttrezzo(attrezzo);

        if (aggiunto) {
            partita.getStanzaCorrente().removeAttrezzo(attrezzo);
            System.out.println("Hai preso: " + attrezzo.getNome());
        } else {
            System.out.println("Borsa piena");
        }
    }

   
}