package com.office.library.book.user;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.office.library.book.BookDto;
import com.office.library.user.member.UserMemberService;

import lombok.RequiredArgsConstructor;

//@Controller("user.Bookcontroller")
@Controller
@RequestMapping("/book/user")
@RequiredArgsConstructor
public class BookController {

	final private String CLASS_NAME = "[BookController]";
	
	final private BookService bookService;
	
	final private UserMemberService userMemberService;
	
//  @RequiredArgsConstructor 덕에 안써도됨
//	public BookController(BookService bookService) {
//		this.bookService = bookService;
//	}
	
	@GetMapping("/searchBookConfirm")
	public String searchBookConfirm(BookDto bookDto, Model model) {
		System.out.println(CLASS_NAME.concat("searchBookConfirm()"));
		
		String nextPage = "user/book/search_book_form";
		
		List<BookDto> bookDtos =
				bookService.searchBookConfirm(bookDto);
		
		model.addAttribute("bookDtos", bookDtos);
		
		return nextPage;
	}
	
	@GetMapping("/bookDetail")
	public String bookDetail(@RequestParam("b_no") int b_no, Model model) {
		System.out.println(CLASS_NAME.concat("bookDetail()"));
		
		String nextPage = "user/book/book_detail";
		
		BookDto bookDto = bookService.bookDetail(b_no);
		
		model.addAttribute("bookDto", bookDto);
		
		return nextPage;
		
	}
	
	@GetMapping("/rentalBookConfirm") 
	public String rentalBookConfirm(
			@RequestParam("b_no") int b_no, 
			HttpSession session) {
		System.out.println(CLASS_NAME.concat("rentalBookConfirm()"));
		
		String nextPage = "user/book/rental_book_ok";
		
		Object obj = session.getAttribute("signInedUserMemberID");
		if (obj == null)
			return "redirect:/user/member/loginForm";
		
		int u_m_no = userMemberService.getUserMemberservice(String.valueOf(obj));
		int result = bookService.rentalBookConfirm(b_no, u_m_no);
		
		if (result <= 0)
			nextPage = "user/book/rental_book_ng";
		
		return nextPage;
	}
}
