package cinemax;

import cinemax.service.AuthenticationService;
import cinemax.service.PrenotazioneService;
import cinemax.service.ProiezioniService;
import cinemax.ui.MenuConsole;

import java.io.IOException;

public class Cinemax {
    public static void main(String[] args) throws IOException {

        AuthenticationService auth = new AuthenticationService();
        ProiezioniService proiezioniService = new ProiezioniService();
        PrenotazioneService prenotazioneService = new PrenotazioneService(proiezioniService, auth);

        MenuConsole menu = new MenuConsole(auth, proiezioniService, prenotazioneService);
        menu.avvia();
    }

    //test

    //ProiezioniService p = new ProiezioniService();

    //System.out.println(p.cercaProiezioni("lord of the rings",null,null,null,null,null));

    //List<Proiezione> risultato = proiezioniService.cercaProiezioni(null,null,null,null,null,null);
    //System.out.println("Proiezioni trovate: " + risultato.size());


}



