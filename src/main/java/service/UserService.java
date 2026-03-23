package service;

import java.util.List;
import beans.Utilisateur;
import dao.UtilisateurDao;

public class UserService {

    public boolean add(String prenom, String nom, String login, String password) {
        Utilisateur utilisateur = new Utilisateur(prenom, nom, login, password);
        return UtilisateurDao.ajouter(utilisateur);
    }

    public boolean update(int id, String prenom, String nom, String login, String password) {
        Utilisateur utilisateur = UtilisateurDao.trouver(id);

        if (utilisateur == null) {
            return false;
        }

        utilisateur.setPrenom(prenom);
        utilisateur.setNom(nom);
        utilisateur.setLogin(login);
        utilisateur.setPassword(password);

        return UtilisateurDao.modifier(utilisateur);
    }

    public boolean delete(int id) {
        Utilisateur utilisateur = UtilisateurDao.trouver(id);

        if (utilisateur == null) {
            return false;
        }

        UtilisateurDao.supprimer(id);
        return true;
    }

    // ✅ NOUVELLE MÉTHODE
    public List<Utilisateur> list() {
        return UtilisateurDao.lister();
    }
}
