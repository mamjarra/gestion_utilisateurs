package filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

//protege toutes les url sauf la page de login
@WebFilter(urlPatterns = {"/add", "/edit", "/list", "/delete"})
public class AuthFilter implements Filter{
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        HttpSession session = req.getSession(false);

        //verifie si l'attribut user existe en session
        boolean loggedIn = (session != null && session.getAttribute("user") != null);

        if (loggedIn) {
            // L'utilisateur est connecte, on laisse passer la requête
            chain.doFilter(request, response);
        } else {
            // Non connecte : redirection vers login
            res.sendRedirect(req.getContextPath() + "/login");
        }
    }

}
