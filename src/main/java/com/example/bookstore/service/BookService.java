package com.example.bookstore.service;

import com.example.bookstore.dto.BookDto;
import com.example.bookstore.dto.BookSearchParametersDto;
import com.example.bookstore.dto.CreateBookRequestDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BookService {
    BookDto save(CreateBookRequestDto requestDto);

    BookDto update(Long id, CreateBookRequestDto requestDto);

    void deleteById(Long id);

    Page<BookDto> findAll(Pageable pageable);

    BookDto findById(Long id);

    Page<BookDto> search(BookSearchParametersDto searchParameters, Pageable pageable);
}
