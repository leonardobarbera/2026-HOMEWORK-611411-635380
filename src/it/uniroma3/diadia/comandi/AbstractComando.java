package it.uniroma3.diadia.comandi;
import java.util.*;

public abstract class AbstractComando implements Comando {

	private String parametro;
	private String nome;

	private static final String NOME_PACKAGE_COMANDI = "it.uniroma3.diadia.comandi.";
	private static final String PREFISSO_COMANDO = "Comando";

	private static Set<String> comandiDisponibili = new TreeSet<>();

	public AbstractComando() {
		String nomeClasseCompleto = this.getClass().getName();

		String nomeClasse = nomeClasseCompleto.substring(NOME_PACKAGE_COMANDI.length());

		this.nome = nomeClasse.substring(PREFISSO_COMANDO.length()).toUpperCase();

		if (!this.nome.equals("NonValido")) {
			comandiDisponibili.add(this.nome);
		}
	}

	public static Set<String> getComandiDisponibili() {
		return comandiDisponibili;
	}

	@Override
	public String getNome() {
		return this.nome;
	}

	@Override
	public void setParametro(String parametro) {
		this.parametro = parametro;
	}

	@Override
	public String getParametro() {
		return this.parametro;
	}
}