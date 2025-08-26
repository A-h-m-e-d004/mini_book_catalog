package com.ahmed.Book_Catalog.bookmapper;

import com.ahmed.Book_Catalog.bookDtos.BookDto;
import com.ahmed.Book_Catalog.bookDtos.BookUpdateDto;
import com.ahmed.Book_Catalog.model.Book;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {

	public Book toBook(BookDto bookDto){
		Book book = new Book();
		book.setName(bookDto.name());
		book.setAuthor(bookDto.author());
		book.setReview(bookDto.review());
		book.setRating(bookDto.rating());
		return book;
	}

	public BookDto toBookDto(Book book){
		return new BookDto(book.getName(), book.getAuthor(), book.getRating(), book.getReview());
	}

	public BookUpdateDto toBookUpdateDto(BookDto bookDto){
		return new BookUpdateDto(bookDto.rating(), bookDto.review());
	}
}
