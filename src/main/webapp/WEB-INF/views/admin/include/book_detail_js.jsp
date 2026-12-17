<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
    
<script>
	
	function deleteBook(b_no) {
		console.log('deletBook()');
		console.log('b_no()', b_no);
		
		let result = confirm('도서를 정말 삭제 하시겠십니까?');
		console.log('result', result);
		if (result) {
			location.herf='<c:url 
		value="/book/admin/deleteBookConfirm?b_no="/>'+ b_no;
		}
		
	}		
	
</script>