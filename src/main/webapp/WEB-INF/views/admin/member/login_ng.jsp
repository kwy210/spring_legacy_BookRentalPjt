<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<head>
<meta charset="UTF-8">
<jsp:include page="../../include/title.jsp" />
<link href="<c:url value='/resources/css/admin/login_result.css' />" rel="stylesheet" type="text/css">
</head>
<body>
    <jsp:include page="../../include/header.jsp" />
    
    <jsp:include page="../include/nav.jsp" />

    <section>
    <div id="section_wrap">
    	<div class="word"> 
    	<h3>로그인 실패</h3>
    	<span>만약 관리자 회원가입을 했다면, 최고 관리자(super admin)에게 승인 요청후 하세요.</span>
    	</div>
    	
       
        <div class="others">
        	<a href="<c:url value='/admin/member/loginForm'/>">로그인</a>
        	<a href="<c:url value='/admin/member/createAccountForm'/>">create Account</a>
        </div>
    </div>
    </section>

    <jsp:include page="../../include/footer.jsp" />
</body>
</html>