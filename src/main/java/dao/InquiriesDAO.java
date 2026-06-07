package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InquiriesDAO {
	private final String JDBC_URL = "jdbc:h2:tcp://localhost/~/sukkiriShop";
	private final String DB_USER = "sa";
	private final String DB_PASS = "";
	
	//inquiriesテーブルにuserid,inquiryを追加
	public boolean addInquiry(int userid, String inquiry) {
		try {
			Class.forName("org.h2.Driver");
		}catch(ClassNotFoundException e) {
			throw new IllegalStateException("JDBCドライバを読み込めませんでした");
		}
		
		try(Connection conn = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS)){
			String sql = "INSERT INTO inquiries(user_id, content) VALUES(?, ?)";
			PreparedStatement pStmt = conn.prepareStatement(sql);
			pStmt.setInt(1, userid);
			pStmt.setString(2, inquiry);
			
			pStmt.executeUpdate();
			
		}catch(SQLException e){
			e.printStackTrace();
			return false;
		}
		
		return true;
	}
	
	//inquiriesテーブルから削除
	public boolean deleteInquiry(int id,int userid) {
		try {
			Class.forName("org.h2.Driver");
		}catch(ClassNotFoundException e) {
			throw new IllegalStateException("JDBCドライバを読み込めませんでした");
		}
		
		try(Connection conn = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS)){
			
			String sql = "DELETE FROM inquiries WHERE id = ? AND user_id = ?";
			PreparedStatement pStmt = conn.prepareStatement(sql);
			pStmt.setInt(1, id);
			pStmt.setInt(2, userid);
			
			pStmt.executeUpdate();
			
		}catch(SQLException e){
			e.printStackTrace();
			return false;
		}
		return true;
	}
}
