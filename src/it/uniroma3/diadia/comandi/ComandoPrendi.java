package it.uniroma3.diadia.comandi;
import it.uniroma3.diadia.Partita;


public class ComandoPrendi implements Comando{
	
	
	private String nomeAttrezzo;
	
	
	
	@Override
	public void esegui(Partita partita) {
		if(partita.getStanzaCorrente().hasAttrezzo(nomeAttrezzo)) {
			System.out.println("Attrezzo preso");
			partita.getGiocatore().lasciaAttrezzoBorsa(partita.getStanzaCorrente().getAttrezzo(nomeAttrezzo));
			partita.getStanzaCorrente().removeAttrezzo(partita.getStanzaCorrente().getAttrezzo(nomeAttrezzo));
		}
		else {
			System.out.println("Attrezzo non presente nella stanza");
		}
		
	}
	
	@Override
	public void setParametro(String parametro) {
		this.nomeAttrezzo = parametro;
	}

	@Override
	public String getNome() {
		return "ComandoPrendi";
	}

	@Override
	public String getParametro() {	
		return this.nomeAttrezzo;
	}
}
