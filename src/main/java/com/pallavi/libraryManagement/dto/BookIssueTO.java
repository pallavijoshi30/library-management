package com.pallavi.libraryManagement.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookIssueTO {
    @NotNull
    private Integer userId;
    @NotNull
    private Integer bookId;
}
