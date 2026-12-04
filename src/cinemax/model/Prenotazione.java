package cinemax.model;

import java.time.LocalDateTime;

public class Prenotazione {

    private final String codice;
    private final String nome;
    private final String cognome;
    private final Proiezione proiezione;
    private final int numeroBiglietti;
    private final double costoUnitario;
    private final double costoTotale;

    // costruttore + getter

    public Prenotazione(String codice, String nome, String cognome, Proiezione proiezione, int numeroBiglietti, double costoUnitario, double costoTotale) {
        this.codice = codice;
        this.nome = nome;
        this.cognome = cognome;
        this.proiezione = proiezione;
        this.numeroBiglietti = numeroBiglietti;
        this.costoUnitario = costoUnitario;
        this.costoTotale = costoTotale;

    }

    public String getCodice() {
        return codice;
    }

    public String getNome() {
        return nome;
    }

    public String getCognome() {
        return cognome;
    }

    public Proiezione getProiezione() {
        return proiezione;
    }

    public int getNumeroBiglietti() {
        return numeroBiglietti;
    }

    public double getCostoUnitario() {
        return costoUnitario;
    }

    public double getCostoTotale() {
        return costoTotale;
    }

    @Override
    public String toString() {
        String cliente = (nome + " " + cognome).trim();
        return "Prenotazione " + codice + " - cliente: " + cliente + "\n  " + proiezione + "\n  " + numeroBiglietti + " biglietti, unitario " + String.format("%.2f", costoUnitario) + " €, totale " + String.format("%.2f", costoTotale) + " €";
    }

}


