package it.uniroma3.diadia;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Configurazione {

	private static final String NOME_FILE_PROPERTIES = "diadia.properties";
	private static Properties properties;

	private static void caricaProperties() {
		properties = new Properties();

		try {
			InputStream inputStream = Configurazione.class.getClassLoader()
					.getResourceAsStream(NOME_FILE_PROPERTIES);

			properties.load(inputStream);

			inputStream.close();
		} catch (IOException e) {
			System.out.println("Errore nel caricamento del file diadia.properties");
		}
	}

	public static int getCfuIniziali() {
		if (properties == null) {
			caricaProperties();
		}

		String valore = properties.getProperty("cfu.iniziali");
		return Integer.parseInt(valore);
	}

	public static int getPesoMaxBorsa() {
		if (properties == null) {
			caricaProperties();
		}

		String valore = properties.getProperty("borsa.peso.max");
		return Integer.parseInt(valore);
	}
}