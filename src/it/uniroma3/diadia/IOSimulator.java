package it.uniroma3.diadia;
import java.util.*;
public class IOSimulator implements IO {

    private List<String> righeDaLeggere;
    private List<String> messaggiProdotti;

    public IOSimulator(List<String> righeDaLeggere) {
        this.righeDaLeggere = new LinkedList<>(righeDaLeggere);
        this.messaggiProdotti = new LinkedList<>();
    }

    @Override
    public void mostraMessaggio(String messaggio) {
        this.messaggiProdotti.add(messaggio);
    }

    @Override
    public String leggiRiga() {
    	 if (this.righeDaLeggere.isEmpty()) {
             return "fine";
         }

         return this.righeDaLeggere.remove(0);
    }

    public String getMessaggioProdotto(int indice) {
        return this.messaggiProdotti.get(indice);
    }

    public int getNumeroMessaggiProdotti() {
        return this.messaggiProdotti.size();
    }
    
    public List<String> getMessaggiProdotti(){
    	return this.messaggiProdotti;
    }
}