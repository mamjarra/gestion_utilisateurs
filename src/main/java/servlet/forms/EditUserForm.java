package servlet.forms;

import java.util.HashMap;
import java.util.Map;

public class EditUserForm {
private String id, nom, prenom, login, password;
	
	private Map<String, String> errors = new HashMap<String, String>();
	
	private static final String EMPTY_FIELD_MESSAGE = "Vous devez renseigner ce champ";
	

	public EditUserForm()
	{}
	

	public EditUserForm(String id, String nom, String prenom, String login, String password)
	{
		
		this.id = id;
		this.nom = nom;
		this.prenom = prenom;
		this.login = login;
		this.password = password;
			}
	
	public boolean validate() 
	{
		validateEmptyFileds();
		
		return this.errors.isEmpty();
		
	}
	
	
	public void validateEmptyFileds()
	{
		if(id == null || id.isBlank())
		{
			errors.put("id", EMPTY_FIELD_MESSAGE);
			
		}
		else if(!id.isBlank() && !id.matches("\\d+"))
				{
					errors.put("id","Id incorrect" );
				}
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
		
		
	}
	
	

	
	
	public String getId() {
        return id;
    }
	 public void setId(String id) {
	        this.id = id;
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

    
    
    public Map<String, String> getErrors()
    {
    	return errors;
    }

}
