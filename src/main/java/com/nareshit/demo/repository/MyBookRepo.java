package com.nareshit.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nareshit.demo.entity.MyBook;

public interface MyBookRepo extends JpaRepository<MyBook,Long>{

}
