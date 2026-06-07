package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.Login;
import model.User;
import model.Users;

public class UsersDAO {
	private final String JDBC_URL = "jdbc:h2:tcp://localhost/~/sukkiriShop";
	private final String DB_USER = "sa";
	private final String DB_PASS = "";
	
	//ログイン情報を調べる
	public Users findByLogin(Login login) {
		Users users = null;
		
		try {
			Class.forName("org.h2.Driver");
		}catch(ClassNotFoundException e) {
			throw new IllegalStateException("JDBCドライバを読み込めませんでした");
		}
		
		try(Connection conn = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS)){
			String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
			PreparedStatement pStmt = conn.prepareStatement(sql);
			pStmt.setString(1,login.getUsername());
			pStmt.setString(2, login.getPassword());
			
			ResultSet rs = pStmt.executeQuery();
			
			if(rs.next()) {
				int id = rs.getInt("id");
				String username = rs.getString("username");
				String email = rs.getString("email");
				String password = rs.getString("password");
				users = new Users(id,username,email,password);
			}
			
		}catch(SQLException e){
			e.printStackTrace();
			return null;
		}
		return users;
	}
	
	//usersテーブルにuserを追加し、追加した情報を返す
	public Users addUser(User user) {
		Users users = null;
		
		try {
			Class.forName("org.h2.Driver");
		}catch(ClassNotFoundException e) {
			throw new IllegalStateException("JDBCドライバを読み込めませんでした");
		}
		
		try(Connection conn = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS)){
			String sql = "INSERT INTO users(username,email,password) values(?,?,?)";
			PreparedStatement pStmt = conn.prepareStatement(sql);
			pStmt.setString(1, user.getUsername());
			pStmt.setString(2, user.getEmail());
			pStmt.setString(3, user.getPassword());
			
			pStmt.executeUpdate();
			
			String sql2 = "SELECT * FROM users WHERE username = ? AND email = ? AND password = ?";       //ここから修正5/28
			PreparedStatement pStmt2 = conn.prepareStatement(sql2);
			pStmt2.setString(1, user.getUsername());
			pStmt2.setString(2, user.getEmail());
			pStmt2.setString(3, user.getPassword());
			ResultSet rs = pStmt2.executeQuery();
			
			if(rs.next()) {
				int id = rs.getInt("id");
				String username = rs.getString("username");
				String email = rs.getString("email");
				String password = rs.getString("password");
				users = new Users(id,username,email,password);                                            //ここまで修正5/28
			}
		}catch(SQLException e){
			e.printStackTrace();
			return null;
		}
		return users;
	}
	
	//DBにあるemailと一致するメールアドレスを数える
	public int countEmail(String email) {
		int count=0;
		try {
			Class.forName("org.h2.Driver");
		}catch(ClassNotFoundException e) {
			throw new IllegalStateException("JDBCドライバを読み込めませんでした");
		}
		
		try(Connection conn = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS)){
			String sql = "SELECT COUNT(*) FROM users WHERE email = ?";
			PreparedStatement pStmt = conn.prepareStatement(sql);
			pStmt.setString(1, email);
			ResultSet rs = pStmt.executeQuery();
			
			if(rs.next()) {
				count = rs.getInt(1);
			}
		}catch(SQLException e){
			e.printStackTrace();
			return 1;
		}
		return count;
	}
}
