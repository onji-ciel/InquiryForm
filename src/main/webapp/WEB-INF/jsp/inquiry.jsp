<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>お問い合わせ入力</title>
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

textarea{
	width: 300px;
	height: 120px;
	resize: none;
}
</style>
</head>
<body>
<h1>お問い合わせ</h1>
<a href="MypageServlet">マイページ（履歴確認）</a>
<form action="InquiryServlet" method="post">
<div class="row">
	<label>お名前</label>
	<input type="text" name="name" value="<c:out value='${name1}'/>" readonly>
</div>
<div class="row">
	<label>メールアドレス</label>
	<input type="text" name="mail" value="<c:out value='${mail1}'/>" readonly>
</div>
<div class="row">
	<label>お問い合わせ内容</label>
	<textarea name="inquiry"><c:out value="${inquiry1}"/></textarea>
</div>
<button type="submit">送信</button>
</form>
</body>
</html>