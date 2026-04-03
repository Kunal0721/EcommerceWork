package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

public class ProductDao {

	private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
	private static final String URL = "jdbc:mysql://localhost:3306/servlet2";
	private static final String USERNAME = "root";
	private static final String PASSWORD = "root";

	public static Connection getConnection() {
		Connection con = null;
		try {

			Class.forName(DRIVER);
			con = DriverManager.getConnection(URL, USERNAME, PASSWORD);

		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		return con;
	}

	public int save(Products em) {
		int i = 0;
		try (Connection con = getConnection();
				PreparedStatement pst = con.prepareStatement(
						"insert into products(title, category, brand, description, rating, price) values(?, ?, ?, ?, ?, ?)");) {

			pst.setString(1, em.getTitle());
			pst.setString(2, em.getCategory());
			pst.setString(3, em.getBrand());
			pst.setString(4, em.getDescription());
			pst.setInt(5, em.getRating());
			pst.setDouble(6, em.getPrice());

			i = pst.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return i;
	}

	public List<Products> getAll() {
		List<Products> list = new LinkedList<>();
		try (Connection con = getConnection();
				PreparedStatement pst = con.prepareStatement("select * from products");) {

			ResultSet rs = pst.executeQuery();
			while (rs.next()) {
				list.add(new Products(rs.getInt("id"), rs.getString("title"), rs.getString("category"),
						rs.getString("brand"), rs.getString("description"), rs.getInt("rating"),
						rs.getDouble("price")));

			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return list;
	}

	public Products getProduct(int id) {
		Products pr = null;
		try (Connection con = getConnection();
				PreparedStatement pst = con.prepareStatement("select * from products where id = ?");) {
			pst.setInt(1, id);

			ResultSet rs = pst.executeQuery();
			while (rs.next()) {
				pr = new Products(rs.getInt("id"), rs.getString("title"), rs.getString("category"),
						rs.getString("brand"), rs.getString("description"), rs.getInt("rating"), rs.getDouble("price"));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return pr;
	}

}
