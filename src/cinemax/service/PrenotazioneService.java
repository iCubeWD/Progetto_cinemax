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
import java.nio.file.Path;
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

    private final ProiezioniService proiezioniService;
    private final AuthenticationService auth;

    public PrenotazioneService(ProiezioniService proiezioniService, AuthenticationService auth) throws IOException {
        this.proiezioniService = proiezioniService;
        this.auth = auth;
        caricaPrenotazioni();
    }

    private void caricaPrenotazioni() throws IOException {
        Path file = Paths.get("data", "prenotazioni.csv");
        if (!Files.exists(file)) {
            return;                                   // nessuna prenotazione ancora
        }

        List<String> righe = Files.readAllLines(file);
        for (int i = 1; i < righe.size(); i++) {
            if (righe.get(i).isBlank()) {
                continue;
            }
            String[] c = righe.get(i).split(";", -1);

            Utente cliente = auth.cercaPerUsername(c[1].trim());
            LocalDateTime dataOra = LocalDateTime.parse(c[2].trim(), FORMATO_FILE);
            Proiezione proiezione = proiezioniService.cercaProiezioneDaDataOra(dataOra);

            if (cliente == null || proiezione == null) {
                continue;
            }

            Prenotazione f = new Prenotazione(c[0].trim(), cliente, proiezione,
                    Integer.parseInt(c[3].trim()), Double.parseDouble(c[4].trim()));
            prenotazioni.add(f);
        }
    }


    public List<Prenotazione> cercaPrenotazioni(String codice, String nome, String cognome, String titolo, LocalDate dataInizio, LocalDate dataFine) {

        List<Prenotazione> risultato = new ArrayList<>();

        for (Prenotazione p : prenotazioni) {

            // codice della prenotazione
            if (codice != null && !p.getCodice().equalsIgnoreCase(codice))
                continue;

            // nome e cognome del cliente
            if (nome != null && !p.getUtente().getNome().equalsIgnoreCase(nome))
                continue;
            if (cognome != null && !p.getUtente().getCognome().equalsIgnoreCase(cognome))
                continue;

            // titolo, anche parziale
            if (titolo != null && !p.getProiezione().getFilm().getTitolo().toLowerCase()
                    .contains(titolo.toLowerCase()))
                continue;

            // intervallo di date
            LocalDate giorno = p.getProiezione().getDataOra().toLocalDate();
            if (dataInizio != null && giorno.isBefore(dataInizio))
                continue;
            if (dataFine != null && giorno.isAfter(dataFine))
                continue;

            risultato.add(p);
        }
        return risultato;
    }

    public void visualizzaPrenotazioneBigliettaio(List<Prenotazione> risultati, int scelta) {
        if (risultati == null && (scelta < 1  || scelta > risultati.size())) {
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



    public void visualizzaPrenotazioniUtente(String username){

        List<Prenotazione> risultato = new ArrayList<>();

        for(Prenotazione p : prenotazioni){
            if(!p.getUtente().getUsername().toLowerCase().equals(username.toLowerCase()))
                continue;
            risultato.add(p);
        }
        if (risultato.isEmpty()) {
            System.out.println("Nessuna prenotazione effettuata");
            return;
        }
        for(Prenotazione ris : risultato) {
            System.out.println(ris.toString());
        }
        return;
    }
}