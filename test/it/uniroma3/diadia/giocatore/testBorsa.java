package it.uniroma3.diadia.giocatore;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.attrezzi.Attrezzo;

class testBorsa {
	
	private Borsa borsa;
	private Attrezzo spada;
	

	@BeforeEach
	void setUp() throws Exception {
		this.borsa=new Borsa();
		this.spada=new Attrezzo("Spada", 2);
	}

	
	//Test per il metodo is empty
	@Test
	void testisEmptyTrue() {
		assertTrue(this.borsa.isEmpty(),"isEmptyTrue has failed");
	}
	
	@Test 
	void testisEmptyFalse() {
		this.borsa.addAttrezzo(spada);
		assertFalse(this.borsa.isEmpty(),"isEmptyFalse has failed");
	}
	
	//Test per il metodo get peso max
	
	@Test
	void testgetPesoMaxDefault() {
		assertEquals(10,this.borsa.getPesoMax(), "getPesoMaxDefaul has failed");
	}
	@Test
	void testgetPesoMaxModificato() {
		Borsa borsa15 = new Borsa(15);
		assertEquals(15,borsa15.getPesoMax(), "getPesoMaxModificato has failed");
	}
	
	//Test per il metodo has attrezzo
	
	@Test
	void testhasAttrezzoFalse() {
		assertFalse(this.borsa.hasAttrezzo("Spada"),"hasAttrezzoFalse has failed");
	}
	@Test
	void testhasAttrezzoTrue() {
		this.borsa.addAttrezzo(this.spada);
		assertTrue(this.borsa.hasAttrezzo("Spada"),"hasAttrezzoTrue has failed");
	}
	
	//Test per il metodo add attrezzo
	
	@Test
	void testaddAttrezzoTrue() {
		assertTrue(this.borsa.addAttrezzo(this.spada),"addAttrezzo has failed");
	}
	
	@Test
	void testaddAttrezzoFalse(){
		Attrezzo clava = new Attrezzo("Clava",11); //supera la capacità della borsa
		assertFalse(this.borsa.addAttrezzo(clava),"addAttrezzoFalse has failed");	
	}
	
	
	//Test per il metodo remove attrezzo
	
	@Test 
	void testremoveAttrezzo() {
		borsa.addAttrezzo(this.spada);
		assertEquals(spada,this.borsa.removeAttrezzo("Spada"), "removeAttrezzo has failed");
	}
	
	@Test
	void testremoveAttrezzoNonPresente() {
		assertNull(this.borsa.removeAttrezzo("Clava"),"removeAttrezzoNonPresente has failed");  //Clava non è neanche in borsa
	}
	@Test
	void testremoveAttrezzoNull() {
		assertNull(this.borsa.removeAttrezzo(null),"removeAttrezzoNull has failed");
	}
	
	//Test per il metodo get peso
	
	@Test 
	void testgetPeso(){
		this.borsa.addAttrezzo(spada);
		assertEquals(2,this.borsa.getPeso(),"getPeso has failed");
	}
	
	@Test
	void testgetPesoBorsaVuota() {
		assertEquals(0,this.borsa.getPeso(),"getPesoBorsaVuota has failed");
	}
	
	
	
}