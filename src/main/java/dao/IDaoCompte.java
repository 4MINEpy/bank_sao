package dao;

import java.util.List;
import entities.Compte;

public interface IDaoCompte {
    void addCompte(Compte c);
    List<Compte> getAllComptes();
    Compte getCompteById(int id);
    void updateCompte(Compte c);
    void deleteCompte(int id);
}
