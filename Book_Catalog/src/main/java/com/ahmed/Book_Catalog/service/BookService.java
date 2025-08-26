package com.ahmed.Book_Catalog.service;


import com.ahmed.Book_Catalog.bookDtos.BookDto;
import com.ahmed.Book_Catalog.bookDtos.BookUpdateDto;
import com.ahmed.Book_Catalog.bookmapper.BookMapper;
import com.ahmed.Book_Catalog.exceptionhandel.BookNotFoundException;
import com.ahmed.Book_Catalog.model.Book;
import com.ahmed.Book_Catalog.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class BookService {

	private final BookRepository bookRepository;

	private final BookMapper bookMapper;

	public BookService(BookRepository bookRepository, BookMapper bookMapper) {
		this.bookRepository = bookRepository;
		this.bookMapper = bookMapper;
	}

	public BookDto addBook(BookDto bookDto){
		Book book = bookMapper.toBook(bookDto);
		Book saved = bookRepository.save(book);
		return bookMapper.toBookDto(saved);
	}

	public List<BookDto> findAllBooks(){
		return bookRepository.findAll().stream().map(bookMapper::toBookDto).collect(Collectors.toList());
	}

	public void deleteBookByName(String name){
		bookRepository.deleteByName(name);
	}
	
	public BookDto findBookById(Integer id){
		Book book = bookRepository.findById(id).orElseThrow(() -> new BookNotFoundException("Book not found with id " + id));
		return bookMapper.toBookDto(book);
	}

	public BookDto updateBook(Integer id, BookUpdateDto bookUpdateDto){
		Book book = bookRepository.findById(id).orElseThrow(() -> new BookNotFoundException("Book not found with id " + id));
		book.setRating(bookUpdateDto.rating());
		book.setReview(bookUpdateDto.review());
		Book updatedBook = bookRepository.save(book);
		return bookMapper.toBookDto(updatedBook);
	}

}
