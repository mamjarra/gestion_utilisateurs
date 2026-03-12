package web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.UserService;
import servlet.forms.AddUserForm;

import java.io.IOException;

//import beans.Utilisateur;
//import dao.UtilisateurDao;

/**
 * Servlet implementation class AddUser
 */
@WebServlet("/add")
public class AddUser extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	private static final String USER_FROM_VIEW = "/WEB-INF/userForm.jsp";
	
	private UserService service = new UserService ();

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setAttribute("isAddForm", true);
		// TODO Auto-generated method stub
		getServletContext().getRequestDispatcher(USER_FROM_VIEW).forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		AddUserForm form = new AddUserForm(
				request.getParameter("nom"),
				request.getParameter("prenom"),
				request.getParameter("login"),
				request.getParameter("password"),
				request.getParameter("passwordBis")
		);
		
		request.setAttribute("isAddForm", true);
		if(form.validate()) {
			
			if(service.add(form.getNom(), form.getPrenom(), form.getLogin(), form.getPassword()))
			{
				response.sendRedirect("list");
			}
				
			else
			{
				request.setAttribute("message", "Echec de l'ajout");
				request.getRequestDispatcher(USER_FROM_VIEW ).forward(request, response);
			}
		}
	
			
			
		
		else
		{
			request.setAttribute("message", "Echec de l'ajout");
			request.setAttribute("errors", form.getErrors());
			request.setAttribute("form", form);

			request.getRequestDispatcher(USER_FROM_VIEW ).forward(request, response);
		}

		
	}

}
