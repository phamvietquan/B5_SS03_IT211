package com.example.b5_ss03_it211.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BookRequest {

    @NotBlank(message = "Tiêu đề sách không được để trống")
    private String title;

    @NotBlank(message = "Tên tác giả không được để trống")
    private String author;

    @NotNull(message = "Năm xuất bản không được để trống")
    private Integer year;

    @NotNull(message = "Trạng thái không được để trống")
    private Boolean available;
}
