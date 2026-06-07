package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

import model.UserInfo;

public class InquiriesUsersDAO {
	private final String JDBC_URL = "jdbc:h2:tcp://localhost/~/sukkiriShop";
	private final String DB_USER = "sa";
	private final String DB_PASS = "";
	
	//マイページ（履歴確認）表示用の情報を取得
	public ArrayList<UserInfo> getUserInfo(int userid, int judgeSort) {
		ArrayList<UserInfo> userinfo = new ArrayList<>();
		
		try {
			Class.forName("org.h2.Driver");
		}catch(ClassNotFoundException e) {
			throw new IllegalStateException("JDBCドライバを読み込めませんでした");
		}
		
		try(Connection conn = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS)){
			String sql = "SELECT i.id, i.created_at, u.username, u.email, i.content FROM inquiries i INNER JOIN users u ON i.user_id = u.id WHERE u.id = ?";
			if(judgeSort==1) {
				sql += "ORDER BY i.created_at DESC";
			}else if(judgeSort==2) {
				sql += "ORDER BY i.created_at ASC";
			}
			
			PreparedStatement pStmt = conn.prepareStatement(sql);
			pStmt.setInt(1, userid);
			
			ResultSet rs = pStmt.executeQuery();
			
			while(rs.next()) {
				int id = rs.getInt("id");
				LocalDate date = rs.getDate("created_at").toLocalDate();
				String username = rs.getString("username");
				String email = rs.getString("email");
				String inquiry = rs.getString("content");
				
				userinfo.add(new UserInfo(id, date, username, email, inquiry));
			}
		}catch(SQLException e){
			e.printStackTrace();
			return null;
		}
		return userinfo;
	}
}
