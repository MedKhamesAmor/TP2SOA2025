package serveur;

import jakarta.xml.ws.Endpoint;
import service.Calculatrice;

public class ServeurJWS {
    public static void main(String[] args) {
        String url = "http://localhost:8080/calculatrice";

        System.out.println("Démarrage du service web Calculatrice...");
        System.out.println("URL du service: " + url);

        // Publication du service web
        Endpoint endpoint = Endpoint.publish(url, new Calculatrice());

        System.out.println("Service web publié avec succès!");
        System.out.println("WSDL disponible à: " + url + "?wsdl");
        System.out.println("Appuyez sur Entrée pour arrêter le serveur...");

        try {
            System.in.read();
        } catch (Exception e) {
            e.printStackTrace();
        }

        endpoint.stop();
        System.out.println("Service arrêté.");
    }
}