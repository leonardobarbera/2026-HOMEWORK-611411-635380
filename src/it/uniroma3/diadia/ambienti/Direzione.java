package it.uniroma3.diadia.ambienti;

public enum Direzione {
	NORD,SUD,EST,OVEST;

	
	
	
	public Direzione opposta() {
		if(this == NORD) return SUD;
		if(this == SUD) return NORD;
		if(this == EST) return OVEST;
		if(this == OVEST) return EST;
		return null;
	}
	
	public static Direzione daStringa(String direzione) {
		if(direzione.equals("nord")) return NORD;
		if(direzione.equals("sud")) return SUD;
		if(direzione.equals("est")) return EST;
		if(direzione.equals("ovest")) return OVEST;
		return null;
	}
}


