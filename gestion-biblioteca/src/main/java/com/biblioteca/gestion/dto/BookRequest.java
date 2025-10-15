package com.biblioteca.gestion.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class BookRequest {
    @NotBlank
    private String title;
    private String author;
    private String isbn;
    private Integer publishedYear;
    @NotNull
    private Integer totalCopies;
    private Long libraryId;

}
