package it.uniroma3.diadia.personaggi;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class Cane extends AbstractPersonaggio{
	
	final static String MESSAGGIO_DOPO_MORSO = "Il cane ti ha morso! hai perso CFU";
	
	private String ciboPreferito;
	private Attrezzo attrezzoLasciato;
	
	public Cane(String nome,String presentazione,String ciboPreferito,Attrezzo attrezzoLasciato) {
		super(nome,presentazione);
		this.ciboPreferito = ciboPreferito;
		this.attrezzoLasciato = attrezzoLasciato;
	}

	@Override
	public String agisci(Partita partita) {
		partita.getGiocatore().setCfu(partita.getGiocatore().getCfu()-1);
		
		return  MESSAGGIO_DOPO_MORSO;
	}
	
	@Override 
	public String riceviRegalo(Attrezzo attrezzo, Partita partita) {
		if(attrezzo.getNome().equals(ciboPreferito)) {
			if(this.attrezzoLasciato != null) {
				partita.getStanzaCorrente().addAttrezzo(this.attrezzoLasciato);
				this.attrezzoLasciato = null;
				return "Il cane scodinzola felice e lascia cadere un attrezzo.";
				
			}
			return "Il cane apprezza il regalo, ma non ha più nulla da lasciare.";
		}
		partita.getGiocatore().setCfu(partita.getGiocatore().getCfu()-1);
		return "Il cane non gradisce il regalo e ti morde! Hai perso un CFU.";
	}

}
