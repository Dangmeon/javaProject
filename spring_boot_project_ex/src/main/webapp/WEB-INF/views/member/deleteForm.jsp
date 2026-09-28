<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>회원 탈퇴</title>
<c:import url="/WEB-INF/views/layout/head.jsp" />
<script type="text/javascript" src="<c:url value='/js/delete.js'/>"></script>
</head>
<body>
	<div id="wrap">
		<!-- top -->
		<c:import url="/WEB-INF/views/layout/top.jsp" />

		<section>
			<!-- content -->
			<h1 id="title">회원 탈퇴</h1>
			<form id="deleteForm" method="post" action="<c:url value='/member/delete'/>">
				<p>비밀번호를 입력하세요.</p>

				<input type="password" id="memPwd" name="memPwd"> <input type="submit"
					value="회원탈퇴">
			</form>
		</section>

		<c:import url="/WEB-INF/views/layout/bottom.jsp" />
	</div>
</body>
</html>