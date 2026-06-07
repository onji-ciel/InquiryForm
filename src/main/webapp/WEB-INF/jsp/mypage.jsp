<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>マイページ</title>
</head>
<body>
<h1>マイページ</h1>
<p></p>
<form action="MypageServlet" method="get">
	<input type="radio" name="judgeSort" value="1" onchange="this.form.submit()">最新順<br>
	<input type="radio" name="judgeSort" value="2" onchange="this.form.submit()">古い順<br>
</form>
<p></p>
<table border="1">
	<tr>
		<th>お問い合わせ日時</th>
		<th>ユーザー名</th>
		<th>メールアドレス</th>
		<th>お問い合わせ内容</th>
		<th>削除</th>
	</tr>
	
	<c:forEach var="s" items="${userinfo}">
		<tr>
			<td>${s.date}</td>
			<td><c:out value="${s.username}"/></td>
			<td><c:out value="${s.email}"/></td>
			<td style="white-space: pre-wrap;"><c:out value="${s.inquiry}"/></td>
			<td>
				<form action="DeleteInquiryServlet" method="post" onsubmit="return confirm('本当に削除しますか?');">
					<input type="hidden" name="id" value="${s.id}">
					<button type="submit">削除</button>
				</form>
			</td>
		</tr>
	</c:forEach>
</table>
<p>
<form action="InquiryServlet" method="get">
<button type="submit">戻る</button>
</form>
</p>
<p>
<div style="color: red"><c:out value="${deleteErrorMsg}"/></div>
</p>
</body>
</html>