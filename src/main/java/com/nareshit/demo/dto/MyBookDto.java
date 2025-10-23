package com.nareshit.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class MyBookDto {
    private Long id;
    private String name;
    private String author;
    private double price;

}