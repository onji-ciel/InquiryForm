<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>お問い合わせ確認</title>
<style>
	th,td{
		text-transform: none;
	}
</style>
</head>
<body>
<h1>入力内容をご確認ください。</h1>
<p>
問題なければ「確定」、修正する場合は「キャンセル」をクリックしてください。
</p>
<table border="1">
	<tr>
		<th>項目</th>
		<th>入力内容</th>
	</tr>
	<tr>
		<th>お名前</th>
		<td><c:out value="${name}"/></td>
	</tr>
	<tr>
		<th>メールアドレス</th>
		<td><c:out value="${mail}"/></td>
	</tr>
	<tr>
		<th>お問い合わせ内容</th><!--ここから修正5/28  -->
		<td>
			<c:choose>
				<c:when test="${empty inquiry}">
					<span style="color:red;">
						<div  style="white-space: pre-wrap;"><c:out value="入力内容を確認してください。"/></div>
					</span>
				</c:when>
				<c:otherwise>
					<div  style="white-space: pre-wrap;"><c:out value="${inquiry}"/></div>
				</c:otherwise>
			</c:choose><!--ここまで修正5/28  -->
		</td>
	</tr>
</table>
<button onclick="location.href='AddInquiryServlet'"
	<c:if test="${empty inquiry}">
	disabled
	</c:if>
>確定</button>
<button onclick="location.href='InquiryServlet'">キャンセル</button>
<p>
<c;out style="color:red;" value="${DBerrorMsg}"/>
</p>
</body>
</html>