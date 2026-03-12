package web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.UserService;
import servlet.forms.EditUserForm;

import java.io.IOException;

import beans.Utilisateur;
import dao.UtilisateurDao;

/**
 * Servlet implementation class ModifierUtilisateur
 */
@WebServlet("/edit")
public class ModifierUtilisateur extends HttpServlet {
private static final long serialVersionUID = 1L;
    
    
    private static final String USER_FROM_VIEW = "/WEB-INF/userForm.jsp";
	
	private UserService service = new UserService ();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	String id = request.getParameter("id");

		if (id != null && id.matches("[0-9]+"))
		{
			Utilisateur utilisateur = UtilisateurDao.getById(Integer.parseInt(id));

			if (utilisateur != null)
			{
				request.setAttribute("form", utilisateur);
				getServletContext().getRequestDispatcher(USER_FROM_VIEW ).forward(request, response);
				return;
			}
		}

		response.sendRedirect("list");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        EditUserForm form = new EditUserForm(
        		request.getParameter("id"),
				request.getParameter("nom"),
				request.getParameter("prenom"),
				request.getParameter("login"),
				request.getParameter("password")
				
		);
        
     
        request.setAttribute("isAddForm", false);
        request.setAttribute("isAddUserForm", false);
		
		
		if(form.validate()) {
			int userId = Integer.parseInt(form.getId());
			if(service.update(userId, form.getNom(), form.getPrenom(), form.getLogin(), form.getPassword()))
			{
				response.sendRedirect("list");
			}
				
			else
			{
				request.setAttribute("message", "Echec de la mis a jour");
				request.getRequestDispatcher(USER_FROM_VIEW ).forward(request, response);
			}
		}
	
			
			
		
		else
		{
			request.setAttribute("message", "Echec de la mis a jour");
			request.setAttribute("errors", form.getErrors());
			request.setAttribute("form", form);

			request.getRequestDispatcher(USER_FROM_VIEW ).forward(request, response);
		}

		
	

    }
}
