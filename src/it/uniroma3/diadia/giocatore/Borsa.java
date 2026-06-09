package it.uniroma3.diadia.giocatore;

import it.uniroma3.diadia.attrezzi.Attrezzo;
import java.util.*;

public class Borsa {
	public final static int DEFAULT_PESO_MAX_BORSA = 10;
	private int pesoMax;
	private Map<String,Attrezzo> attrezzi;
	
	public Borsa() {
		this(DEFAULT_PESO_MAX_BORSA);
	}
	public Borsa(int pesoMax) {
		this.pesoMax = pesoMax;
		this.attrezzi = new HashMap<>(); 
	}
	
	public boolean addAttrezzo(Attrezzo attrezzo) {
		if (attrezzo == null) return false;
		if (this.getPeso()+attrezzo.getPeso()>this.pesoMax) return false;
		this.attrezzi.put(attrezzo.getNome(), attrezzo);
		return true;
	}
	
	
	public int getPesoMax() {
		return pesoMax;
	}
	
	public Attrezzo getAttrezzo(String nomeAttrezzo) {
		return this.attrezzi.get(nomeAttrezzo);
	}
	
	public int getPeso() {
		int peso = 0;
		for(Attrezzo i :attrezzi.values()) {
			peso += i.getPeso();
		}
		return peso;
	}
	
	public boolean isEmpty() {
		return this.attrezzi.isEmpty();
	}
	
	public boolean hasAttrezzo(String nomeAttrezzo) {
		return this.attrezzi.containsKey(nomeAttrezzo);
	}
	
	
	public Attrezzo removeAttrezzo(String nomeAttrezzo) {
		return this.attrezzi.remove(nomeAttrezzo);
	}
	
	
	public String toString() {
		StringBuilder s = new StringBuilder();

		if (!this.isEmpty()) {
			s.append("Contenuto borsa ("+this.getPeso()+"kg/"+this.getPesoMax()+"kg): ");
			for (Attrezzo i: attrezzi.values()) {
				s.append(i.toString()+" ");
			}
						
		}
		else
			s.append("Borsa vuota");
		return s.toString();
	}
	
	public List<Attrezzo> getContenutoOrdinatoPerPeso(){
		 List<Attrezzo> lista = new ArrayList<>(this.attrezzi.values());
		 
		 Collections.sort(lista, new Comparator<Attrezzo>() {
			 @Override
			 public int compare(Attrezzo a1,Attrezzo a2) {
				 int confrontoPeso = Integer.compare(a1.getPeso(), a2.getPeso());
				 if(confrontoPeso != 0) return confrontoPeso;
				 
				 return a1.getNome().compareTo(a2.getNome());
		
			 }
		});
		 return lista;	 
	}
	
	public SortedSet<Attrezzo> getContenutoOrdinatoPerNome(){
		SortedSet<Attrezzo> insiemeOrdinato = new TreeSet<>(new Comparator<Attrezzo>() {
			@Override
			public int compare(Attrezzo a1,Attrezzo a2) {
				return a1.getNome().compareTo(a2.getNome());
			}
		});
		insiemeOrdinato.addAll(this.attrezzi.values());
		return insiemeOrdinato;
	}
	
	public Map<Integer,Set<Attrezzo>> getContenutoRaggruppatoPerPeso(){
		Map<Integer,Set<Attrezzo>> mappa = new TreeMap<>();
		
		for(Attrezzo atr : this.attrezzi.values()) {
			int peso = atr.getPeso();
			if(!mappa.containsKey(peso)) {
				mappa.put(peso, new TreeSet<>(new Comparator<Attrezzo>() {
					@Override
					public int compare(Attrezzo a1,Attrezzo a2) {
						return a1.getNome().compareTo(a2.getNome());
					}
				}));
			}
			mappa.get(peso).add(atr);
		}
		
		return mappa;
	}
	
	public SortedSet<Attrezzo> getSortedSetOrdinatoPerPeso(){
		SortedSet<Attrezzo> insiemeOrdinatoPerPeso= new TreeSet<>(new Comparator<Attrezzo>() {
			@Override
			public int compare(Attrezzo a1,Attrezzo a2) {
				int confrontoPeso = Integer.compare(a1.getPeso(),a2.getPeso());
				
				if(confrontoPeso != 0) return confrontoPeso;
				
				return a1.getNome().compareTo(a2.getNome());
			}
		});
		insiemeOrdinatoPerPeso.addAll(this.attrezzi.values());
		return insiemeOrdinatoPerPeso;
	}
	
	
}