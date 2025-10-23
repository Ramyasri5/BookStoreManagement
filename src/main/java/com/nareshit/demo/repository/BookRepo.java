package com.nareshit.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nareshit.demo.entity.Book;

public interface BookRepo extends JpaRepository<Book,Long> {

	

}
