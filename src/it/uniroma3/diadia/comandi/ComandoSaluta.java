package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.personaggi.*;



public class ComandoSaluta extends AbstractComando {

	@Override
	public void esegui(Partita partita) {
			AbstractPersonaggio personaggio = partita.getStanzaCorrente().getPersonaggio();
			
			if(personaggio == null) {
				System.out.println("Non c'è nessun personaggio da salutare...");
			}
			else {
				System.out.println(personaggio.saluta());
			}	
	}
	
}
