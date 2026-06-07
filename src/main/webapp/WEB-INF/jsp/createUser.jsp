<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ユーザー登録</title>
<style>
.row{
	display: flex;
	aligin-items: center;
	margin-bottom: 10px;
}

label{
	width: 120px;
}

input{
	width: 200px;
}

</style>
</head>
<body>
<h1>ユーザー登録</h1>
<p></p>
<form action="CreateUserServlet" method="post">
<div class="row">
	<label>ユーザー名</label>
	<input type="text" name="username" value="<c:out value='${username}'/>">
</div>
<div class="row">
	<label>メールアドレス</label>
	<input type="text" name="email" value="<c:out value='${mail}'/>">
</div>
<div class="row">
	<label>パスワード</label>
	<input type-"text" name="password">
</div>
<button type="submit">送信</button>
</form>
<p><div style="color:red"><c:out value="${errorMsg}"/></div></p> 
</body>
</html>