package service;

import java.util.ArrayList;

import beans.Utilisateur;
import dao.UtilisateurDao;
public class UserService {
	public boolean add(String nom, String prenom, String login, String password) 
	{
		Utilisateur utilisateur = new Utilisateur(nom, prenom, login, password);
		if(UtilisateurDao.ajouter(utilisateur))
		{
			return true;
		}
		
		return false;
	}
	
	public ArrayList<Utilisateur> getList() {
        return UtilisateurDao.lister();
    }
	
	
	public boolean update(int id, String nom, String prenom, String login, String password) 
	{
	    Utilisateur utilisateur = UtilisateurDao.getById(id);

	    if(utilisateur != null)
	    {
	        utilisateur.setNom(nom);
	        utilisateur.setPrenom(prenom);
	        utilisateur.setLogin(login);
	        utilisateur.setPassword(password);

	        return UtilisateurDao.modifier(utilisateur); // ⚠️ PAS ajouter !
	    }

	    return false;
	}
	
	public boolean delete(int id) 
	{
		
		if(UtilisateurDao.supprimer(id))
		{
			return true;
		}
		
		return false;
	}
	
	

}
