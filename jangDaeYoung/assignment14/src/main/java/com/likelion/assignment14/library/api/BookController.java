package com.likelion.assignment14.library.api;

import com.likelion.assignment14.global.code.dto.ApiResponse;
import com.likelion.assignment14.library.api.dto.response.BookListApiResponse;
import com.likelion.assignment14.library.application.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @GetMapping("/raw")
    public ResponseEntity<String> getBookRaw(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {

        String response = bookService.getBookListRaw(page, size);
        return ResponseEntity.ok(response);
    }


    @GetMapping("/from-api")
    public ResponseEntity<ApiResponse<BookListApiResponse>> getBookFromApi(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {

        BookListApiResponse response = bookService.getBookListXml(page, size);
        return ResponseEntity.ok(ApiResponse.onSuccess(response));
    }
}
