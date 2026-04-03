package controller;

import java.io.IOException;

import org.mindrot.jbcrypt.BCrypt;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.UserDao;
import model.Users;

@WebServlet("/signup")
public class SignUpServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private UserDao dao = new UserDao();

	public SignUpServlet() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.getRequestDispatcher("signup.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String name = request.getParameter("name");
		String username = request.getParameter("username");
		String password= request.getParameter("password");
		String roles= request.getParameter("role");
		String email= request.getParameter("email");
		String hashp = BCrypt.hashpw(password, BCrypt.gensalt());
		
		Users user = new Users(name, username, hashp, email, roles);

		int i = dao.saveUser(user);
		if (i != 0) {
			response.sendRedirect("login");
		} else {
			System.out.println("Something went wrong !!");
		}

	}

}
