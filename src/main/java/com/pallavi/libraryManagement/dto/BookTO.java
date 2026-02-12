package com.pallavi.libraryManagement.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookTO {
    @NotBlank
    private String bookName;
    @NotBlank
    private String authorName;
}
