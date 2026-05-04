package it.uniroma3.diadia.comandi;
import it.uniroma3.diadia.Partita;

public class ComandoPosa implements Comando {

	private String nomeAttrezzo;
	
	@Override
	public void esegui(Partita partita) {
		if(partita.getGiocatore().getBorsa().hasAttrezzo(nomeAttrezzo)) {
			partita.getStanzaCorrente().addAttrezzo(partita.getGiocatore().getBorsa().getAttrezzo(nomeAttrezzo));
			partita.getGiocatore().prendiAttrezzoBorsa(nomeAttrezzo);
			System.out.println("Attrezzo posato");
			
		}
		else {
			System.out.println("Attrezzo non presente nella borsa");
		}
	}
	
	
	@Override
	public void setParametro(String parametro) {
		this.nomeAttrezzo = parametro;
		
	}


	@Override
	public String getNome() {
		return "ComandoPosa";
	}


	@Override
	public String getParametro() {
		return this.nomeAttrezzo;
	}

}
