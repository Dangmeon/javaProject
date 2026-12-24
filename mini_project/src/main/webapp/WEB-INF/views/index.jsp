<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>SCENTORY</title>

<link rel="stylesheet" href="<c:url value='/css/common.css'/>">

<link rel="stylesheet" href="<c:url value='/css/Header.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Hero.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Category.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Event.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Main.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Footer.css'/>">

</head>
<body>

	<div class="page">

		<jsp:include page="/WEB-INF/views/layouts/header.jsp" />

		<jsp:include page="/WEB-INF/views/layouts/hero.jsp" />

		<jsp:include page="/WEB-INF/views/layouts/category.jsp" />

		<jsp:include page="/WEB-INF/views/layouts/event.jsp" />

		<jsp:include page="/WEB-INF/views/layouts/main.jsp" />

		<jsp:include page="/WEB-INF/views/layouts/footer.jsp" />

	</div>

</body>
</html>