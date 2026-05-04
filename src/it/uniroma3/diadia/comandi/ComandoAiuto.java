package it.uniroma3.diadia.comandi;
import it.uniroma3.diadia.Partita;

public class ComandoAiuto implements Comando{
	
	static final private String[] elencoComandi = { "| VAI |: utilizza questo comando seguito da una "
			+ "direzione per muoverti all'interno dell'Università\n",
			"| PRENDI |: utilizza questo comando seguito "
			+ "dal nome di un attrezzo presente nella stanza per raccoglierlo e conservarlo nella borsa\n",
			"| POSA |: utilizza questo comando seguito dal nome di un attrezzo presente nella tua borsa per posarlo nella stanza\n",
			"| GUARDA |: utilizza questo comando per avere informazioni sulla stanza corrente e sullo stato della partita\n",
			
			"| AIUTO |: utilizza questo comando per rileggere le istruzioni\n", 
			"| FINE |: utilizza questo comando per terminare il gioco in qualsiasi momento\n"};

	
	
	
	@Override
	public void esegui(Partita partita) {
		
		for(int i=0; i< elencoComandi.length; i++) 
			System.out.print(elencoComandi[i]);
		System.out.println();
		
	}
	
	@Override
	public void setParametro(String parametro) {
		
	}

	@Override
	public String getNome() {
		return "ComandoAiuto";
	}

	@Override
	public String getParametro() {
		return null;
	}
	
	
}
