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
import java.util.UUID;

import static cinemax.model.Proiezione.FORMATO;

public class PrenotazioneService {
    private final ArrayList<Prenotazione> prenotazioni = new ArrayList<Prenotazione>();
    private static final DateTimeFormatter FORMATO_FILE = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public void caricaPrenotazioni() throws IOException {
        List<String> righe = Files.readAllLines(Paths.get("data", "prenotazioni.csv"));
        ProiezioniService proiezioniService = new ProiezioniService();
        for (int i = 1; i < righe.size(); i++) {
            if (righe.get(i).isBlank()) { // salta le righe vuote
                continue;
            }
            String[] c = righe.get(i).split(";", -1);

            LocalDateTime dataOra = LocalDateTime.parse(c[2].trim(), FORMATO_FILE);
            Proiezione prj = proiezioniService.cercaProiezioneDaDataOra(dataOra);

            double costoUnitario;
            if (prj != null) {
                costoUnitario = prj.getPrezzo();
            } else {
                costoUnitario = 0.0;
            }

            Prenotazione f = new Prenotazione(c[0].trim(), c[1].trim(), // se in Prenotazione hai nome/cognome e nel CSV c'è username, qui va nome o username "",          // cognome (o aggiungi un campo/colonna dedicata se ti serve) prj, Integer.parseInt(c[3].trim()), costoUnitario);
            //c0 = codice, c1 = username, c2 = data_ora_biglietti, c3 = numero_biglietti

            prenotazioni.add(f);
        }
    }


    public List<Prenotazione> cercaPrenotazioni(String codice, Utente u, String titolo, LocalDate dataInizio, LocalDate datafine) {
        List<Prenotazione> risultato = new ArrayList<>();

        for(Prenotazione p : prenotazioni){

            //codice della prenotazione
            if(codice!=null && !p.getCodice().toLowerCase().equals(codice.toLowerCase()))
                continue;

            //nome e cognome
            if(nome!=null && !p.getNome().toLowerCase().equals(nome.toLowerCase()))
                continue;
            if(cognome!=null && !p.getCognome().toLowerCase().equals(cognome.toLowerCase()))
                continue;

            // titolo, anche parziale
            if(titolo!=null && !p.getProiezione().getFilm().getTitolo().toLowerCase().contains(titolo.toLowerCase()))
                continue;

                //intervallo di date
            if (dataInizio != null || datafine != null) {
                if (p.getProiezione() == null || p.getProiezione().getDataOra() == null) {
                    continue;
                }
                LocalDate giorno = p.getProiezione().getDataOra().toLocalDate();
                if (dataInizio != null && giorno.isBefore(dataInizio)) {
                    continue;
                }
                if (datafine != null && giorno.isAfter(datafine)) {
                    continue;
                }
            }

                risultato.add(p);

            } return risultato;

        }

    public void visualizzaPrenotazioni(List<Prenotazione> risultati, int scelta) {
        if (risultati == null  scelta < 1  scelta > risultati.size()) {
            System.out.println("Selezione non valida.");
            return;
        }

        Prenotazione p = risultati.get(scelta - 1);
        System.out.println("\n=== DETTAGLI PRENOTAZIONE ===");
        System.out.println("Codice: " + p.getCodice());

        if (p.getUtente() != null) {
            System.out.println("Cliente: " + p.getUtente().getNome() + " " + p.getUtente().getCognome());
        }

        if (p.getProiezione() != null) {
            System.out.println("Data e ora: " + p.getProiezione().getDataOra());
        }

        System.out.println("Numero biglietti: " + p.getNumeroBiglietti());
        System.out.println("Costo unitario: " + p.getCostoUnitario());
        System.out.println("Costo totale: " + (p.getNumeroBiglietti() * p.getCostoUnitario()));

    }
    public boolean creaPrenotazione(String nome, String cognome, LocalDateTime dataOraProiezione, int numBiglietti) {
        try {
            ProiezioniService prj = new ProiezioniService();
            Proiezione p = prj.cercaProiezioneDaDataOra(dataOraProiezione); //cerca la proiezione corrispondente alla data e ora passata come parametro

            if(p != null) {
                Files.writeString(Paths.get("../../../data/prenotazioni.csv"), UUID.randomUUID().toString() + ';' + nome + ';' + cognome + ';' + dataOraProiezione.toString() + ';' + numBiglietti + ';' + p.getPrezzo(), StandardOpenOption.APPEND);
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}