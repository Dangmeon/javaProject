<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>회원정보</title>
<c:import url="/WEB-INF/views/layout/head.jsp"/>
</head>

<body>

<div id="wrap">

    <c:import url="/WEB-INF/views/layout/top.jsp"/>

    <section>

        <h1 id="title">내 정보</h1>

        <table>
            <tr>
                <th>아이디</th>
                <td>${dto.memId}</td>
            </tr>

            <tr>
                <th>이름</th>
                <td>${dto.memName}</td>
            </tr>

            <tr>
                <th>휴대폰 번호</th>
                <td>${dto.memHp}</td>
            </tr>

            <tr>
                <th>이메일</th>
                <td>${dto.memEmail}</td>
            </tr>

            <tr>
                <th>우편번호</th>
                <td>${dto.memZipcode}</td>
            </tr>

            <tr>
                <th>주소</th>
                <td>
                    ${dto.memAddress1}
                    ${dto.memAddress2}
                </td>
            </tr>
        </table>

        <br>

        <a href="<c:url value='/member/updateForm'/>">
            회원정보 수정
        </a>

    </section>

    <c:import url="/WEB-INF/views/layout/bottom.jsp"/>

</div>

</body>
</html>