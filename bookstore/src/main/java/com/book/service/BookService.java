package com.book.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.book.entity.Book;
import com.book.repo.BookRepo;


@Service
public class BookService {

	@Autowired
	private BookRepo brepo;
	
	public void save(Book b) {
		brepo.save(b);
	}
	public List<Book> getAllBook() {
		return brepo.findAll();
	}
	public Book getBookById(int id) {
		return brepo.findById(id).get();
	}
	public void deleteById(int id) {
		brepo.deleteById(id);
	}
}

