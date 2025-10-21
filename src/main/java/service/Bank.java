package service;

import java.util.List;

import entities.Compte;
import dao.ImpDaoCompte;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;

@WebService(serviceName = "BankService")
public class Bank {
    
    ImpDaoCompte dao = new ImpDaoCompte();

    @WebMethod(operationName="ConversionEuroToDT")
    public float convertToUSD(float c) {
        float rate = 1.3f; 
        return c * rate;
    }

    @WebMethod
    public void createCompte(Compte c) {
        dao.addCompte(c);
    }

    @WebMethod
    public List<Compte> listComptes() {
        return dao.getAllComptes();
    }

    @WebMethod
    public Compte getCompteById(int id) {
        return dao.getCompteById(id);
    }
}
