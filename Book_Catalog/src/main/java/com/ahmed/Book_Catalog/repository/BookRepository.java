package com.ahmed.Book_Catalog.repository;

import com.ahmed.Book_Catalog.model.Book;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Integer> {
	@Transactional
	void deleteByName(String name);
}
