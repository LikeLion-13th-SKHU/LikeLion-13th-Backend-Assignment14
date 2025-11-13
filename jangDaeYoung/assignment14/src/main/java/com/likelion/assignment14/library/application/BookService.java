package com.likelion.assignment14.library.application;



import com.likelion.assignment14.library.api.dto.response.BookListApiResponse;
import com.likelion.assignment14.library.client.BookApiClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class BookService {

    private final BookApiClient bookApiClient;

    public String getBookListRaw(int page, int size){
        return bookApiClient.getBookListAsString(page, size);
    }

    public BookListApiResponse getBookListXml(int page, int size){
        return bookApiClient.getBookListAsXml(page, size);
    }

}
