package it.uniroma3.diadia.ambienti;

public class StanzaBuia extends Stanza {
	private String nomeAttrezzo;
	
	public StanzaBuia(String nome, String nomeAttrezzo) {
		super(nome);
		this.nomeAttrezzo = nomeAttrezzo;
	}
	
	
	@Override
	public String getDescrizione() {

		if(this.hasAttrezzo(nomeAttrezzo)) {
			return super.toString();
		}
		return "qui c'è buio pesto...prova ad illuminare la stanza lasciando qualcosa che la illumini";
	}

}
