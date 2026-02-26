package dao;

import model.Message;
import model.Personne;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.sql.PreparedStatement;

public class DAOServices {

    public static List<Message> getPublicMessages() {

        List<Message> messages = new ArrayList<>();

        String sql = "SELECT * FROM Message WHERE idPersonne = 1";

        try (Connection con = DAOUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Message m = new Message();
                m.setIdMessage(rs.getInt("idMessage"));
                m.setIdPersonne(rs.getInt("idPersonne"));
                m.setSujet(rs.getString("sujet"));
                m.setContenu(rs.getString("contenu"));
                messages.add(m);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return messages;
    }

    public static List<String> getPublicSubjects() {

        List<String> sujets = new ArrayList<>();

        String sql = "SELECT sujet FROM Message WHERE idPersonne = 1";

        try (Connection con = DAOUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                sujets.add(rs.getString("sujet"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return sujets;
    }


    public static Personne authenticateUser(String nom,
                                            String prenom,
                                            String motDePasse) {

        String sql = "SELECT * FROM Personne WHERE nom=? AND prenom=? AND motDePasse=?";

        try (Connection con = DAOUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nom);
            ps.setString(2, prenom);
            ps.setString(3, motDePasse);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Personne p = new Personne();

                p.setIdPersonne(rs.getInt("idPersonne"));
                p.setNom(rs.getString("nom"));
                p.setPrenom(rs.getString("prenom"));
                p.setMotDePasse(rs.getString("motDePasse"));

                return p;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public static void addMessage(int idPersonne,
                                  String sujet,
                                  String contenu) {

        String sql = "INSERT INTO Message (idPersonne, sujet, contenu) VALUES (?, ?, ?)";

        try (Connection c = DAOUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, idPersonne);
            ps.setString(2, sujet);
            ps.setString(3, contenu);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static boolean registerUser(String nom,
                                       String prenom,
                                       String motDePasseHache) {

        String sql = "INSERT INTO Personne (nom, prenom, motDePasse) VALUES (?, ?, ?)";

        try (Connection c = DAOUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, nom);
            ps.setString(2, prenom);
            ps.setString(3, motDePasseHache);

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static List<Message> getUserMessages(int idPersonne) {

        List<Message> messages = new ArrayList<>();

        String sql = "SELECT * FROM Message WHERE idPersonne = ?";

        try (Connection con = DAOUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idPersonne);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Message m = new Message();
                m.setIdMessage(rs.getInt("idMessage"));
                m.setIdPersonne(rs.getInt("idPersonne"));
                m.setSujet(rs.getString("sujet"));
                m.setContenu(rs.getString("contenu"));
                messages.add(m);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return messages;
    }

    public static void main(String[] args) {

        List<Message> messages = getPublicMessages();

        for (Message m : messages) {
            System.out.println(m.getSujet() + " - " + m.getContenu());
        }
        List<String> sujets = getPublicSubjects();

        System.out.println("----- Sujets -----");

        for (String s : sujets) {
            System.out.println(s);
        }

        String passwordHash = util.HashUtil.hashPassword("1234");

        boolean ok = registerUser("Ziat", "Youmna", passwordHash);

        System.out.println("Inscription : " + ok);

        String hash = util.HashUtil.hashPassword("1234");

        Personne user =
                authenticateUser("Ziat", "Youmna", hash);

        if (user != null) {
            System.out.println("Connexion réussie : "
                    + user.getNom());
        } else {
            System.out.println("Echec connexion");
        }

    }
}