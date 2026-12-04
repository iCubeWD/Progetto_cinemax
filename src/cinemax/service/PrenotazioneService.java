// Crea, ricerca ed elimina le prenotazioni. controllo posti liberi e genera codici univoci

package cinemax.service;

import cinemax.model.Film;
import cinemax.model.Prenotazione;
import cinemax.model.Proiezione;
import cinemax.model.Ruolo;
import cinemax.model.Utente;

import cinemax.service.ProiezioniService;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import static cinemax.model.Proiezione.FORMATO;

public class PrenotazioneService {
    private final ArrayList<Prenotazione> prenotazioni = new ArrayList<Prenotazione>();
    private static final DateTimeFormatter FORMATO_FILE = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public void caricaPrenotazioni() throws IOException {
        List<String> righe = Files.readAllLines(Paths.get("data", "prenotazioni.csv"));
        for (int i = 1; i < righe.size(); i++) {
            if (righe.get(i).isBlank()) { // salta le righe vuote
                continue;
            }
            String[] c = righe.get(i).split(";", -1);

            ProiezioniService p = new ProiezioniService();

            Proiezione prj = p.cercaProiezioneDaDataOra(((LocalDateTime)c[1]));

            Prenotazione f = new Prenotazione(c[1],c[2],c[3],c[4]);
            //c1 = codice, c2 = username, c3 = data_ora_biglietti, c4 = numero_biglietti

            prenotazioni.add(p);
        }
    }

    public List<Proiezione> cercaPrenotazioni(String titolo, String genere, LocalDate dataInizio, LocalDate datafine, Double prezzomin, Double prezzomax) {
        List<Proiezione> risultato = new ArrayList<>();

        for(Proiezione p : proiezioni){
            risultato.add(p);
        } return risultato;

    }
}