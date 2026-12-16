package com.example.bookstore.dto.book;

import com.example.bookstore.validation.Isbn;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import lombok.Data;

@Data
public class CreateBookRequestDto {
    @NotBlank(message = "is required")
    private String title;
    @NotBlank(message = "is required")
    private String author;
    @Isbn
    private String isbn;
    @NotNull(message = "is required")
    @Positive(message = "must be positive")
    private BigDecimal price;
    private String description;
    private String coverImage;
}
