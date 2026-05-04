package it.uniroma3.diadia;

public class IOSimulator implements IO {

    private String[] righeDaLeggere;
    private String[] messaggiProdotti;

    private int indiceRigheDaLeggere;
    private int indiceMessaggiProdotti;

    public IOSimulator(String[] righeDaLeggere) {
        this.righeDaLeggere = righeDaLeggere;
        this.messaggiProdotti = new String[100];

        this.indiceRigheDaLeggere = 0;
        this.indiceMessaggiProdotti = 0;
    }

    @Override
    public void mostraMessaggio(String messaggio) {
        this.messaggiProdotti[this.indiceMessaggiProdotti] = messaggio;
        this.indiceMessaggiProdotti++;
    }

    @Override
    public String leggiRiga() {
        String riga = this.righeDaLeggere[this.indiceRigheDaLeggere];
        this.indiceRigheDaLeggere++;
        return riga;
    }

    public String getMessaggioProdotto(int indice) {
        return this.messaggiProdotti[indice];
    }

    public int getNumeroMessaggiProdotti() {
        return this.indiceMessaggiProdotti;
    }
}