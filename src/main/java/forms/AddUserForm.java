package forms;

import jakarta.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;

import beans.Utilisateur;

public class AddUserForm {

    private String prenom;
    private String nom;
    private String login;
    private String password;
    private String passwordConfirm;

    private final Map<String, String> erreurs = new HashMap<>();

    public Utilisateur validate(HttpServletRequest request) {

        prenom = request.getParameter("prenom");
        nom = request.getParameter("nom");
        login = request.getParameter("login");
        password = request.getParameter("password");
        passwordConfirm = request.getParameter("passwordConfirm");

        if (prenom == null || prenom.trim().isEmpty()) {
            erreurs.put("prenom", "Le prénom est obligatoire");
        }

        if (nom == null || nom.trim().isEmpty()) {
            erreurs.put("nom", "Le nom est obligatoire");
        }

        if (login == null || login.trim().isEmpty()) {
            erreurs.put("login", "Le login est obligatoire");
        }

        if (password == null || password.trim().isEmpty()) {
            erreurs.put("password", "Le mot de passe est obligatoire");
        } else if (password.length() < 4) {
            erreurs.put("password", "Le mot de passe doit contenir au moins 4 caractères");
        }

        if (passwordConfirm == null || passwordConfirm.trim().isEmpty()) {
            erreurs.put("passwordConfirm", "La confirmation du mot de passe est obligatoire");
        } else if (!password.equals(passwordConfirm)) {
            erreurs.put("passwordConfirm", "Les mots de passe ne correspondent pas");
        }
        
        if (erreurs.isEmpty()) {
            return new Utilisateur(prenom, nom, login, password);
        }

        return null;
    }

    public Map<String, String> getErreurs() {
        return erreurs;
    }

    public boolean hasErrors() {
        return !erreurs.isEmpty();
    }

    public String getPrenom() {
        return prenom;
    }

    public String getNom() {
        return nom;
    }

    public String getLogin() {
        return login;
    }
}
