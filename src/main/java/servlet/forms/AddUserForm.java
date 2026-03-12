package servlet.forms;

import java.util.HashMap;
import java.util.Map;

public class AddUserForm {
	
	
	private String nom, prenom, login, password, passwordBis;
	
	private Map<String, String> errors = new HashMap<String, String>();
	
	private static final String EMPTY_FIELD_MESSAGE = "Vous devez renseigner ce champ";
	
	private static final String DIFFERENT_PASSWORD_MESSAGE = "Les mot de passe ne sont pas conforme";

	public AddUserForm()
	{}
	

	public AddUserForm(String nom, String prenom, String login, String password, String passwordBis)
	{
		
		this.nom = nom;
		this.prenom = prenom;
		this.login = login;
		this.password = password;
		this.passwordBis = passwordBis;
	}
	
	public boolean validate() 
	{
		validateEmptyFileds();
		validatePasswords();
		
		return this.errors.isEmpty();
		
	}
	
	
	public void validateEmptyFileds()
	{
		if(nom == null || nom.isBlank())
		{
			errors.put("nom", EMPTY_FIELD_MESSAGE);
			
		}
		if(prenom == null ||prenom.isBlank())
		{
			errors.put("prenom", EMPTY_FIELD_MESSAGE);
		}
		if(login == null ||login.isBlank())
		{
			errors.put("login", EMPTY_FIELD_MESSAGE);
		}
		if(password == null ||password.isBlank())
		{
			errors.put("password", EMPTY_FIELD_MESSAGE);
		}
		if(passwordBis == null ||passwordBis.isBlank())
		{
			errors.put("passwordBis", EMPTY_FIELD_MESSAGE);
		}
		
	}
	
	public void validatePasswords()
	{
		if(password !=null && !password.equals(passwordBis))
		{
			errors.put("passwordBis", DIFFERENT_PASSWORD_MESSAGE);
		}
	}

	
	
	
	public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPasswordBis() {
        return passwordBis;
    }

    public void setPasswordBis(String passwordBis) {
        this.passwordBis = passwordBis;
    }
    
    public Map<String, String> getErrors()
    {
    	return errors;
    }
	

}
