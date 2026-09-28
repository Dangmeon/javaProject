<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>   

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ex : index</title>
</head>
<body>
	INDEX
	<br>
	<img src="/image/apple.png">

	<div style="text-align: center;">
		<h3>Spring JDBC 연결 예제</h3>
		<br> <a href="<c:url value='/book/listAllBook'/>">전체 도서 조회</a><br>
		<a href="<c:url value='/book/newBookForm'/>">도서 등록</a><br> 
		<a href="<c:url value='/book/bookSearchForm1'/>">도서 검색1</a> <br> 
		<a href="<c:url value='/book/bookSearchForm2'/>">도서 검색2</a> <br> 
		<a href="<c:url value='/book/bookSearchForm3'/>">도서 검색3</a> <br>
	</div>
	
	<h4>Ajax 연습</h4>
	<a href="<c:url value='/loginForm'/>">로그인</a>
	<a href="<c:url value='/loginForm2'/>">로그인</a>
</body>
</html>