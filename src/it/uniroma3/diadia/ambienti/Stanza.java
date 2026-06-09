package it.uniroma3.diadia.ambienti;
import it.uniroma3.diadia.attrezzi.Attrezzo;
import java.util.*;
import it.uniroma3.diadia.personaggi.AbstractPersonaggio;
/**
 * Classe Stanza - una stanza in un gioco di ruolo.
 * Una stanza e' un luogo fisico nel gioco.
 * E' collegata ad altre stanze attraverso delle uscite.
 * Ogni uscita e' associata ad una direzione.
 * 
 * @author docente di POO 
 * @see Attrezzo
 * @version base
*/

public class Stanza {
	
	
	private String nome;
	private Map<String,Attrezzo> attrezzi;
	private Map<Direzione,Stanza> stanzeAdiacenti;
    
    private AbstractPersonaggio personaggio;
    
    /**
     * Crea una stanza. Non ci sono stanze adiacenti, non ci sono attrezzi.
     * @param nome il nome della stanza
     */
    public Stanza(String nome) {
        this.nome = nome;
        this.stanzeAdiacenti = new HashMap<>();
        this.attrezzi = new HashMap<>();
    }

    /**
     * Imposta una stanza adiacente.
     *
     * @param direzione direzione in cui sara' posta la stanza adiacente.
     * @param stanza stanza adiacente nella direzione indicata dal primo parametro.
     */
    public void impostaStanzaAdiacente(Direzione direzione, Stanza stanza) {
       this.stanzeAdiacenti.put(direzione, stanza);
    }

    /**
     * Restituisce la stanza adiacente nella direzione specificata
     * @param direzione
     */
	public Stanza getStanzaAdiacente(Direzione direzione) {
        return this.stanzeAdiacenti.get(direzione);
	}

    /**
     * Restituisce la nome della stanza.
     * @return il nome della stanza
     */
    public String getNome() {
        return this.nome;
    }

    /**
     * Restituisce la descrizione della stanza.
     * @return la descrizione della stanza
     */
    public String getDescrizione() {
        return this.toString();
    }

    /**
     * Restituisce la collezione di attrezzi presenti nella stanza.
     * @return la collezione di attrezzi nella stanza.
     */
    public List<Attrezzo> getAttrezzi() {
        return new ArrayList<>(attrezzi.values());
    }

    /**
     * Mette un attrezzo nella stanza.
     * @param attrezzo l'attrezzo da mettere nella stanza.
     * @return true se riesce ad aggiungere l'attrezzo, false atrimenti.
     */
    public boolean addAttrezzo(Attrezzo attrezzo) {
    	if (attrezzo == null) return false;
    	 if (this.attrezzi.containsKey(attrezzo.getNome())) return false;
        this.attrezzi.put(attrezzo.getNome(), attrezzo);
        return true;
    }

   /**
	* Restituisce una rappresentazione stringa di questa stanza,
	* stampadone la descrizione, le uscite e gli eventuali attrezzi contenuti
	* @return la rappresentazione stringa
	*/
    public String toString() {
    	StringBuilder risultato = new StringBuilder();

    	risultato.append("Ti trovi qui: ");
    	risultato.append(this.nome);

    	risultato.append("\nTipo stanza: ");
    	risultato.append(this.getTipoStanza());

    	risultato.append("\nUscite disponibili: ");

    	for (Direzione i : this.stanzeAdiacenti.keySet()) {
    		risultato.append("[" + i + "] ");
    	}

    	risultato.append("\nAttrezzi nella stanza: ");

    	for (Attrezzo a : this.attrezzi.values()) {
    		risultato.append(a.toString() + " ");
    	}

    	if (this.attrezzi.size() == 0) {
    		risultato.append("Non sono presenti attrezzi nella stanza");
    	}

    	risultato.append("\nPersonaggio nella stanza: ");

    	if (this.personaggio != null) {
    		risultato.append("E' presente ");
    		risultato.append(this.personaggio.getNome());
    	} else {
    		risultato.append("Non e' presente nessun personaggio");
    	}

    	return risultato.toString();
    }

    /**
	* Controlla se un attrezzo esiste nella stanza (uguaglianza sul nome).
	* @return true se l'attrezzo esiste nella stanza, false altrimenti.
	*/
	public boolean hasAttrezzo(String nomeAttrezzo) {
		return this.attrezzi.containsKey(nomeAttrezzo);
	}

	/**
     * Restituisce l'attrezzo nomeAttrezzo se presente nella stanza.
	 * @param nomeAttrezzo
	 * @return l'attrezzo presente nella stanza.
     * 		   null se l'attrezzo non e' presente.
	 */
	public Attrezzo getAttrezzo(String nomeAttrezzo) {
		return this.attrezzi.get(nomeAttrezzo);
	}

	/**
	 * Rimuove un attrezzo dalla stanza (ricerca in base al nome).
	 * @param nomeAttrezzo
	 * @return true se l'attrezzo e' stato rimosso, false altrimenti
	 */
	public boolean removeAttrezzo(Attrezzo attrezzo) {
		if (attrezzo == null) return false;
		return this.attrezzi.remove(attrezzo.getNome()) != null;
		
		
	}
	
	private String getTipoStanza() {
		if (this instanceof StanzaBuia)
			return "stanza buia";

		if (this instanceof StanzaBloccata)
			return "stanza bloccata, una direzione è bloccata...prova a prendere la chiave";

		if (this instanceof StanzaMagica)
			return "stanza magica";

		return "stanza normale";
	}
	
	
	/*metodo per ottenere le direzioni disponibili*/
	public List<Direzione>getDirezioni() {
	    return new ArrayList<>(stanzeAdiacenti.keySet());
	}
	
	public Map<Direzione,Stanza> getMapStanzeAdiacenti(){
		return this.stanzeAdiacenti;
	}
	
	@Override
	public boolean equals(Object obj) {
	    if (this == obj) return true;
	    if (obj == null) return false;
	    if (!(obj instanceof Stanza)) return false;

	    Stanza altra = (Stanza) obj;
	    return this.getNome().equals(altra.getNome());
	}

	@Override
	public int hashCode() {
	    return this.getNome().hashCode();
	}
	
	public void setPersonaggio(AbstractPersonaggio personaggio) {
		this.personaggio = personaggio;
	}
	
	public AbstractPersonaggio getPersonaggio() {
		return this.personaggio;
	}
}