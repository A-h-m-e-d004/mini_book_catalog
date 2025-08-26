package com.ahmed.Book_Catalog.bookDtos;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record BookDto(

		@NotEmpty(message = "The name should be not empty")
		String name,

		@NotEmpty(message = "The author should be not empty")
		String author,

		@NotNull(message = "The rating should be not empty")
		Integer rating,

		@NotEmpty(message = "The review should be not empty")
		String review
) {
}
