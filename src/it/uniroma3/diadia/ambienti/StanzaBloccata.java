package it.uniroma3.diadia.ambienti;

public class StanzaBloccata extends Stanza{
	private Direzione direzione;
	private String nomeAttrezzo;
	
	public StanzaBloccata(String nome,String direzione, String nomeAttrezzo ) {
		super(nome);
		this.direzione = Direzione.daStringa(direzione);
		this.nomeAttrezzo = nomeAttrezzo;
	}
	
	
	@Override 
	public Stanza getStanzaAdiacente(Direzione dir){
		
		if(dir == null) return this;
		
		if(this.direzione.equals(dir) && !this.hasAttrezzo(nomeAttrezzo)) {
			 return this;
		 }
		return super.getStanzaAdiacente(dir);
		
	}
	
	@Override
	public String getDescrizione() {
    	return super.getDescrizione()+
    			"\nPer sbloccare l'uscita ["+ direzione+ "] posare nella stanza l'attrezzo: "+nomeAttrezzo;
	}

}