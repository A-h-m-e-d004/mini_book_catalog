package com.ahmed.Book_Catalog.bookDtos;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record BookUpdateDto(

		@NotNull(message = "The rating should be not empty")
		Integer rating,

		@NotEmpty(message = "The review should be not empty")
		String review
) {
}
