package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.Partita;

public class ComandoAiuto extends AbstractComando {

	@Override
	public void esegui(Partita partita) {
		System.out.println(descrizioneComando("Vai"));
		System.out.println(descrizioneComando("Guarda"));
		System.out.println(descrizioneComando("Prendi"));    //al posto del ciclo for abbiamo scelto questi print per decidere
		System.out.println(descrizioneComando("Posa"));      //l'ordine dei comandi stampati predisponendo vai come primo
		System.out.println(descrizioneComando("Saluta"));
		System.out.println(descrizioneComando("Interagisci"));
		System.out.println(descrizioneComando("Regala"));
		System.out.println(descrizioneComando("Fine"));
		System.out.println(descrizioneComando("Aiuto"));
	}

	private String descrizioneComando(String comando) {
		String comandoMaiuscolo = comando.toUpperCase();

		
		if (comandoMaiuscolo.equals("FINE"))
			return "| FINE |: utilizza questo comando per terminare il gioco in qualsiasi momento";
		
		if (comandoMaiuscolo.equals("PRENDI"))
			return "| PRENDI |: utilizza questo comando seguito dal nome di un attrezzo presente nella stanza per raccoglierlo e conservarlo nella borsa";

		if (comandoMaiuscolo.equals("POSA"))
			return "| POSA |: utilizza questo comando seguito dal nome di un attrezzo presente nella tua borsa per posarlo nella stanza";

		if (comandoMaiuscolo.equals("GUARDA"))
			return "| GUARDA |: utilizza questo comando per avere informazioni sulla stanza corrente e sullo stato della partita";

		if (comandoMaiuscolo.equals("AIUTO"))
			return "| AIUTO |: utilizza questo comando per rileggere le istruzioni";
		
		if (comandoMaiuscolo.equals("VAI"))
			return "| VAI |: utilizza questo comando seguito da una direzione per muoverti all'interno dell'Università";

		if (comandoMaiuscolo.equals("INTERAGISCI"))
			return "| INTERAGISCI |: utilizza questo comando per interagire con il personaggio nella stanza";

		if (comandoMaiuscolo.equals("REGALA"))
			return "| REGALA |: utilizza questo comando seguito dal nome di un attrezzo nella borsa per regalarlo al personaggio nella stanza";

		if (comandoMaiuscolo.equals("SALUTA"))
			return "| SALUTA |: utilizza questo comando per salutare il personaggio nella stanza";

		return "| " + comandoMaiuscolo + " |";
	}
}