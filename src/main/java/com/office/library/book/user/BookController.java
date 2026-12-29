package com.office.library.book.user;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import lombok.RequiredArgsConstructor;

//@Controller("user.Bookcontroller")
@Controller
@RequestMapping("/book/user")
@RequiredArgsConstructor
public class BookController {

	final private String CLASS_NAME = "[BookController]";
	
	final private BookService bookService;
//  @RequiredArgsConstructor 덕에 안써도됨
//	public BookController(BookService bookService) {
//		this.bookService = bookService;
//	}
	
	@GetMapping("/searchBookConfirm")
	public String searchBookConfirm() {
		System.out.println(CLASS_NAME.concat("searchBookConfirm()"));
		
		String nextPage = "";
		
		return nextPage;
	}
	
	
}
