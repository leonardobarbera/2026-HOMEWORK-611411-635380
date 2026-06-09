package it.uniroma3.diadia.comandi;

import java.lang.reflect.InvocationTargetException;
import java.util.Scanner;

public class FabbricaDiComandiIntrospettiva implements FabbricaDiComandi{

    private static final String PACKAGE_COMANDI = "it.uniroma3.diadia.comandi.";
    
    public FabbricaDiComandiIntrospettiva() {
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

    public Comando costruisciComando(String istruzione) {
        String nomeComando = null;
        String parametro = null;

        if (istruzione == null)
            return new ComandoNonValido();

        Scanner scanner = new Scanner(istruzione);

        if (scanner.hasNext())
            nomeComando = scanner.next();

        if (scanner.hasNext())
            parametro = scanner.next();

        scanner.close();

        if (nomeComando == null)
            return new ComandoNonValido();

        Comando comando = this.creaComando(nomeComando);
        comando.setParametro(parametro);

        return comando;
    }

    private Comando creaComando(String nomeComando) {
        String nomeClasse = this.costruisciNomeClasseComando(nomeComando);

        try {
            Class<?> classeComando = Class.forName(nomeClasse);
            return (Comando) classeComando.getDeclaredConstructor().newInstance();
        } 
        catch (ClassNotFoundException e) {
            return new ComandoNonValido();
        } 
        catch (InstantiationException e) {
            return new ComandoNonValido();
        } 
        catch (IllegalAccessException e) {
            return new ComandoNonValido();
        } 
        catch (InvocationTargetException e) {
            return new ComandoNonValido();
        } 
        catch (NoSuchMethodException e) {
            return new ComandoNonValido();
        }
    }

    private String costruisciNomeClasseComando(String nomeComando) {
        return PACKAGE_COMANDI + "Comando" + this.primaLetteraMaiuscola(nomeComando);
    }

    private String primaLetteraMaiuscola(String nomeComando) {
        return nomeComando.substring(0, 1).toUpperCase() + nomeComando.substring(1);
    }
}