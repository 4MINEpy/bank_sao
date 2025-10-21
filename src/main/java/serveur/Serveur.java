package serveur;

import java.util.List;

import javax.xml.ws.Endpoint;

import dao.ImpDaoCompte;
import entities.Compte;
import service.Bank;

public class Serveur {
    public static void main(String[] args) {
    	/* CompteDao dao = new CompteDao();

        List<Compte> comptes = dao.getAllComptes();
        for (Compte compte : comptes) {
            System.out.println(compte);
        } */
        
        String url = "http://localhost:8088/";
        Endpoint.publish(url, new Bank());
        System.out.println("Service déployé.");
    }
}