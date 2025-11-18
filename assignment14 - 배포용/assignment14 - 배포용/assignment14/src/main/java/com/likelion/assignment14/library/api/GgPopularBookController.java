package com.likelion.assignment14.library.api;

import com.likelion.assignment14.global.code.dto.ApiResponse;
import com.likelion.assignment14.library.api.dto.response.GgPopularBookListApiResponse;
import com.likelion.assignment14.library.application.GgPopularBookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/gg/books")
@RequiredArgsConstructor
public class GgPopularBookController {

    private final GgPopularBookService service;

    @GetMapping("/raw")
    public ResponseEntity<String> getBooksRaw(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(service.getBooksRaw(page, size));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<GgPopularBookListApiResponse>> getBooks(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(
                ApiResponse.onSuccess(service.getBooksFromApi(page, size))
        );
    }
}
