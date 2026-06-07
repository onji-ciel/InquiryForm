<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ログイン</title>
<style>
.row{
	display: flex;
	aligin-items: center;
	margin-bottom: 10px;
}
label{
	width: 130px;
}

input{
	width: 200px;
}
</style>
</head>
<body>
<h1>ログイン</h1>
<p></p>
<form action="LoginServlet" method="post">
<div class="row">
	<label>ユーザー名</label>
	<input type="text" name="username" value="<c:out value='${username}'/>">
</div>
<div class="row">
	<label>パスワード</label>
	<input type="text" name="password">
</div>
<button type="submit">送信</button>
</form>
<p style="color:red">${errorMsg}</p> 
<a href="CreateUserServlet">新規ユーザーはこちら</a>
</body>
</html>