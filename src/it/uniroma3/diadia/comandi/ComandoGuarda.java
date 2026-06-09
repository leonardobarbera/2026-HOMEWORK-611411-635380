package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.Partita;

public class ComandoGuarda extends AbstractComando {
	
	@Override
	public void esegui(Partita partita) {
		System.out.println(partita.getStanzaCorrente().getDescrizione() + 
				"\nTi sono rimasti: " + partita.getGiocatore().getCfu() + " CFU");
	}
	
}
