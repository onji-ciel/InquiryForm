package model;

public class ChooseErrorMsg {
	public static String chooseErrorMsg(String username, String email, String password) {
		String errorMsg = "";
		if(username.equals("") || username.length() > 50) {
			errorMsg = "ユーザー名は1文字～50文字で入力してください。";
		}else if(email.equals("") || email.length() > 100) {
			errorMsg = "メールアドレスは1文字～100文字で入力してください。";
		}else if(password.equals("")|| password.length() > 255){
			errorMsg = "パスワードは1文字～255文字で入力してください。";
		}else if(!email.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")) { 
			//メールアドレスが 1文字以上 + @ + 1文字以上 + . + 2文字以上でない
			errorMsg = "メールアドレスの形式が違います。";
		}else if(!password.matches("^[\\x20-\\x7E]+$")) {
			errorMsg = "パスワードは半角のみで入力してください。";
		}
		return errorMsg;
	}
}
