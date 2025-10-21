package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import entities.Compte;
import utilitaire.SingletonConnexion;

public class ImpDaoCompte implements IDaoCompte {

    private Connection con = SingletonConnexion.getConnection();

    @Override
    public void addCompte(Compte c) {
        String sql = "INSERT INTO compte(solde, dateC, num) VALUES (?, ?, ?)";
        try (PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setFloat(1, c.getSolde());
            pst.setDate(2, new java.sql.Date(c.getDateC().getTime()));
            pst.setInt(3, c.getNum());
            pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Compte> getAllComptes() {
        List<Compte> comptes = new ArrayList<>();
        String sql = "SELECT * FROM compte";
        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Compte c = new Compte();
                c.setAccId(rs.getInt("accId"));
                c.setSolde(rs.getFloat("solde"));
                c.setDateC(rs.getDate("dateC"));
                c.setNum(rs.getInt("num"));
                comptes.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return comptes;
    }

    @Override
    public Compte getCompteById(int id) {
        Compte c = null;
        String sql = "SELECT * FROM compte WHERE accId = ?";
        try (PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                c = new Compte();
                c.setAccId(rs.getInt("accId"));
                c.setSolde(rs.getFloat("solde"));
                c.setDateC(rs.getDate("dateC"));
                c.setNum(rs.getInt("num"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return c;
    }

    @Override
    public void updateCompte(Compte c) {
        String sql = "UPDATE compte SET solde=?, dateC=?, num=? WHERE accId=?";
        try (PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setFloat(1, c.getSolde());
            pst.setDate(2, new java.sql.Date(c.getDateC().getTime()));
            pst.setInt(3, c.getNum());
            pst.setInt(4, c.getAccId());
            pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteCompte(int id) {
        String sql = "DELETE FROM compte WHERE accId=?";
        try (PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
