package com.likelion.assignment14.library.application;

import com.likelion.assignment14.library.api.dto.response.LibraryListApiResponse;
import com.likelion.assignment14.library.client.LibraryApiClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class LibraryService {

    private final LibraryApiClient libraryApiClient;

    public String getLibraryListRaw(int page, int perPage){
        return libraryApiClient.getLibraryListAsString(page, perPage);
    }

    public LibraryListApiResponse getLibraryListXml(int page, int perPage){
        return libraryApiClient.getLibraryListAsXml(page, perPage);
    }
}
