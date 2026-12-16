<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<script>
	
	function registerBookForm() {
		console.log('registerBookForm()');
		
		let form = document.register_book_form;
		if (form.b_name.value === '') {
			alert('INPUT BOOK NAME!!');
			form.b_name.focus();
			
		} else if (form.b_author.value === '') {
			alert("책에 저자 이름을 입력하세요");
			form.b_author.focus();
			
		} else if (form.b_publisher.value === '') {
			alert("출판사 이름을 입력하세요");
			form.b_publisher.focus();
			
		} else if (form.b_publish_year.value === '') {
			alert("출판 날짜를 입력하세요");
			form.b_publish_year.focus();
			
		} else if (form.b_isbn.value === '') {
			alert("출판 번호를 입력하세요");
			form.b_isbn.focus();
			
		} else if (form.b_call_number.value === '') {
			alert("책번호를 입력하세요");
			form.b_call_number.focus();
		
		} else if (form.b_rental_able.value === '') {
			alert("책의 랜탈 가능/불가능 을 선택해 주세요");
			form.b_rental_able.focus();
			
		} else {
			form.submit();
			
		}
		
	}
	
</script>