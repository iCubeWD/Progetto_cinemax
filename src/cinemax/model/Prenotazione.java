package cinemax.model;

import java.time.LocalDateTime;

public class Prenotazione {

    private final String codice;
    private final Utente utente;
    private final Proiezione proiezione;
    private final int numeroBiglietti;
    private final double costoUnitario;

    // costruttore + getter

    public Prenotazione(String codice, Utente utente, Proiezione proiezione, int numeroBiglietti, double costoUnitario) {
        this.codice = codice;
        this.utente = utente;
        this.proiezione = proiezione;
        this.numeroBiglietti = numeroBiglietti;
        this.costoUnitario = costoUnitario;


    }

    public String getCodice() {
        return codice;
    }

    public Utente getUtente() {
        return utente;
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
        return numeroBiglietti * costoUnitario;

    }

    @Override
    public String toString() {
        String cliente = (utente.getNome() + " " + utente.getCognome()).trim();
        return "Prenotazione " + codice + " - cliente: " + cliente + "\n  " + proiezione + "\n  " + numeroBiglietti + " biglietti, unitario " + String.format("%.2f", costoUnitario) + " €, totale " + String.format("%.2f", getCostoTotale()) + " €, totale ";
    }

}


