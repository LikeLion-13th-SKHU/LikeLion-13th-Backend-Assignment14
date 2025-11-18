package com.likelion.assignment14.library.application;

import com.likelion.assignment14.library.api.dto.response.GgPopularBookListApiResponse;
import com.likelion.assignment14.library.client.GgPopularBookApiClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GgPopularBookService {

    private final GgPopularBookApiClient apiClient;

    public String getBooksRaw(int page, int size) {
        return apiClient.getBooksAsString(page, size);
    }

    public GgPopularBookListApiResponse getBooksFromApi(int page, int size) {
        return apiClient.getBooks(page, size);
    }
}
