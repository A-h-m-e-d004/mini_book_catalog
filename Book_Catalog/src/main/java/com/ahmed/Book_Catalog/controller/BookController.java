package com.ahmed.Book_Catalog.controller;

import com.ahmed.Book_Catalog.bookDtos.BookDto;
import com.ahmed.Book_Catalog.bookDtos.BookUpdateDto;
import com.ahmed.Book_Catalog.model.Book;
import com.ahmed.Book_Catalog.service.BookService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BookController {

	private final BookService bookService;

	public BookController(BookService bookService) {
		this.bookService = bookService;
	}

	@PostMapping("/book")
	public ResponseEntity<?> addBook(@Valid @RequestBody BookDto bookDto){
		var book = bookService.addBook(bookDto);
		return ResponseEntity.status(HttpStatus.CREATED).body(book);
	}

	@GetMapping("/book/list")
	public List<BookDto> findAllBooks(){
		return bookService.findAllBooks();
	}

	@DeleteMapping("/deletebook/{book-name}")
	public void deleteBookByName(@PathVariable("book-name") String name){
		bookService.deleteBookByName(name);
	}

	@PutMapping("/updatebook/{book-id}")
	public BookDto updateBook(@PathVariable("book-id") Integer id, @Valid @RequestBody BookUpdateDto bookUpdateDto){
		return bookService.updateBook(id, bookUpdateDto);
	}

	@GetMapping("/book/{book-id}")
	public BookDto findBookById(@PathVariable("book-id") Integer id){
		return bookService.findBookById(id);
	}
}
