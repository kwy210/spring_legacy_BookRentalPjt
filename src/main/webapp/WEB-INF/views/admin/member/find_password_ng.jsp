<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<head>
<meta charset="UTF-8">
<jsp:include page="../../include/title.jsp" />
<link href="<c:url value='/resources/css/admin/find_passwoed_result.css' />" rel="stylesheet" type="text/css">
</head>
<body>
    <jsp:include page="../../include/header.jsp" />
    
    <jsp:include page="../include/nav.jsp" />

    <section>
    <div id="section_wrap">
    	<div class="word"> <h3>비밀번호 변경 실패</h3></div>
       
        <div class="others">
        	<a href="<c:url value='/admin/member/loginForm'/>">로그인</a>
        	<a href="<c:url value='/admin/member/findPasswordForm'/>">find password</a>
        </div>
    </div>
    </section>

    <jsp:include page="../../include/footer.jsp" />
</body>
</html>