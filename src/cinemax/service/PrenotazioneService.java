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

            Proiezione prj = p.cercaProiezioneDaDataOra((LocalDateTime)c[2]);

            Prenotazione f = new Prenotazione(c[0],c[1],c[2],c[3]);
            //c0 = codice, c1 = username, c2 = data_ora_biglietti, c3 = numero_biglietti

            prenotazioni.add(p);
        }
    }


        public List<Proiezione> cercaPrenotazioni(String codice, String nome, String cognome, String titolo, LocalDate dataInizio, LocalDate datafine) {
            List<Proiezione> risultato = new ArrayList<>();

            for(Proiezione p : proiezioni){

                //codice della prenotazione
                if(codice!=null && !p.getCodice().getCodice().toLowerCase().equals(codice.toLowerCase()))
                    continue;

                //nome e cognome
                if(nome!=null && !p.getNome().getNome().toLowerCase().equals(nome.toLowerCase()))
                    continue;
                if(cognome!=null && !p.getCognome().getCognome().toLowerCase().equals(cognome.toLowerCase()))
                    continue;

                // titolo, anche parziale
                if(titolo!=null && !p.getFilm().getTitolo().toLowerCase().contains(titolo.toLowerCase()))
                    continue;

                //intervallo di date
                LocalDate giorno = p.getDataOra().toLocalDate();
                if(dataInizio != null && giorno.isBefore(dataInizio))
                    continue;
                if(datafine != null && giorno.isAfter(datafine))
                    continue;

                risultato.add(p);

            } return risultato;

        }
}