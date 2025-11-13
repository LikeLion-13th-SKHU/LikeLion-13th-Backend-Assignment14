package com.likelion.assignment14.library.client;


import com.likelion.assignment14.global.code.status.ErrorStatus;
import com.likelion.assignment14.global.exception.GeneralException;
import com.likelion.assignment14.library.api.dto.response.BookListApiResponse;
import lombok.RequiredArgsConstructor;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Slf4j
@Component
@RequiredArgsConstructor
public class BookApiClient {

    private final RestTemplate restTemplate;

    @Value("${book.api.base-url}")
    private String baseUrl;

    @Value("${book.api.auth-key}")
    private String authKey;

    private final String returnType = "XML";

    //문자열 그대로 반환하는 메서드
    public String getBookListAsString(int pageNo, int perPage){

        String encodedKey = URLEncoder.encode(authKey, StandardCharsets.UTF_8);
        String url = String.format("%s/15112922/v1/uddi:e3d4db2a-3a4d-46a2-8c3d-c87ad7f09773?page=%d&perPage=%d&returnType=%s&serviceKey=%s",
                baseUrl, pageNo, perPage, returnType, encodedKey);


        System.out.println("ssssssssq" + url);

        try {

            return restTemplate.getForObject(new URI(url), String.class);
        } catch (Exception e) {
            log.error("BOOK API 호출 실패 (String)", e);
            throw new GeneralException(ErrorStatus.BOOK_API_ERROR);
        }

    }

    public BookListApiResponse getBookListAsXml(int pageNo, int perPage) {

        // serviceKey URL 인코딩
        String encodedKey = URLEncoder.encode(authKey, StandardCharsets.UTF_8);

        String url = String.format("%s/15112922/v1/uddi:e3d4db2a-3a4d-46a2-8c3d-c87ad7f09773?page=%d&perPage=%d&returnType=%s&serviceKey=%s",
                baseUrl, pageNo, perPage, returnType, encodedKey);

        System.out.println("ssssssssq" + url);

        try {
            return restTemplate.getForObject(new URI(url), BookListApiResponse.class);
        } catch (Exception e) {
            log.error("BOOK API 호출 실패 (XML)", e);
            throw new GeneralException(ErrorStatus.BOOK_API_ERROR);
        }
    }

}
