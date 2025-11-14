package com.likelion.assignment14.library.api;

import com.likelion.assignment14.global.code.dto.ApiResponse;
import com.likelion.assignment14.library.api.dto.response.LibraryListApiResponse;
import com.likelion.assignment14.library.application.LibraryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/library")
@RequiredArgsConstructor
public class LibraryController {

    private final LibraryService libraryService;

    // 원본 XML 문자열 그대로 반환
    @GetMapping("/raw")
    public ResponseEntity<String> getLibraryRaw(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {

        String response = libraryService.getLibraryListRaw(page, size);
        return ResponseEntity.ok(response);
    }

    // DTO로 변환해서 반환
    @GetMapping("/from-api")
    public ResponseEntity<ApiResponse<LibraryListApiResponse>> getLibraryFromApi(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {

        LibraryListApiResponse response = libraryService.getLibraryListXml(page, size);
        return ResponseEntity.ok(ApiResponse.onSuccess(response));
    }
}
