package it.uniroma3.diadia.personaggi;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public abstract class AbstractPersonaggio  {
	
	private String nome;
	private String presentazione;
	private boolean salutato;
	
	
	public AbstractPersonaggio(String nome,String presentazione) {
		this.nome = nome;
		this.presentazione = presentazione;
		this.salutato = false;
		
	}
	
	public String getNome() {
		return this.nome;
	}
	
	public String getPresentazione() {
		return this.presentazione;
	}
	
	public boolean haSalutato() {
		return this.salutato;
	}
	
	public String saluta() {
		this.salutato = true;
		return "Ciao, sono " + this.nome + ". "+ this.presentazione;
	}
	
	public abstract String agisci(Partita partita);
	public abstract String riceviRegalo(Attrezzo attrezzo, Partita partita);

}
