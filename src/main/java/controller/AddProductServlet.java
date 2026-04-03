package controller;

import java.io.File;
import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import model.ProductDao;
import model.Products;

@MultipartConfig
@WebServlet("/addProduct")
public class AddProductServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public AddProductServlet() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String title = request.getParameter("title");
		String brand = request.getParameter("brand");
		String category = request.getParameter("category");
		String description  = request.getParameter("description");
		int rating = Integer.parseInt(request.getParameter("rating"));
		double price = Double.parseDouble(request.getParameter("price"));
		Part pt = request.getPart("img");
		
		String path = "D:\\backend6_7\\Ecommerce\\src\\main\\webapp\\files\\";
		pt.write(path + File.separator + title+pt.getSubmittedFileName());
		
		Products pr = new Products(title+pt.getSubmittedFileName(), category, brand, description, rating, price);
		ProductDao dao = new ProductDao();
		int i = dao.save(pr);
		if(i != 0) {
			response.sendRedirect("show");
		}
		else {
			System.out.println("Something went wrong");
		}
		
	}

}
