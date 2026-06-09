package it.uniroma3.diadia.comandi;
import java.util.Scanner;

public class FabbricaDiComandiFisarmonica implements FabbricaDiComandi {
	
	public FabbricaDiComandiFisarmonica() {
		new ComandoVai();
		new ComandoPrendi();
		new ComandoPosa();
		new ComandoAiuto();
		new ComandoFine();
		new ComandoGuarda();
		new ComandoSaluta();
		new ComandoInteragisci();
		new ComandoRegala();
	}
	
	@Override
	public Comando costruisciComando(String istruzione) {
		Scanner scannerDiParole = new Scanner(istruzione);

		String nomeComando = null;
		String parametro = null;

		if (scannerDiParole.hasNext()) {
			nomeComando = scannerDiParole.next();
			nomeComando = nomeComando.toLowerCase();
		}

		if (scannerDiParole.hasNext()) {
			parametro = scannerDiParole.next();
			parametro = parametro.toLowerCase();
		}

		scannerDiParole.close();

		Comando comando = null;

		if (nomeComando == null) {
			comando = new ComandoNonValido();
		} else if (nomeComando.equals("vai")) {
			comando = new ComandoVai();
		} else if (nomeComando.equals("aiuto")) {
			comando = new ComandoAiuto();
		} else if (nomeComando.equals("fine")) {
			comando = new ComandoFine();
		} else if (nomeComando.equals("guarda")) {
			comando = new ComandoGuarda();
		} else if (nomeComando.equals("prendi")) {
			comando = new ComandoPrendi();
		} else if (nomeComando.equals("posa")) {
			comando = new ComandoPosa();
		} else if (nomeComando.equals("saluta")) {
			comando = new ComandoSaluta();
		} else if (nomeComando.equals("interagisci")) {
			comando = new ComandoInteragisci();
		} else if (nomeComando.equals("regala")) {
			comando = new ComandoRegala();
		} else {
			comando = new ComandoNonValido();
		}

		comando.setParametro(parametro);

		return comando;
	}
	
	
}
