package com.likelion.assignment14.library.client;

import com.likelion.assignment14.global.code.status.ErrorStatus;
import com.likelion.assignment14.global.exception.GeneralException;
import com.likelion.assignment14.library.api.dto.response.LibraryListApiResponse;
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
public class LibraryApiClient {

    private final RestTemplate restTemplate;

    @Value("${library.api.base-url}")
    private String baseUrl;

    @Value("${library.api.auth-key}")
    private String authKey;

    private final String returnType = "XML";
    private final String serviceId = "uddi:e3d4db2a-3a4d-46a2-8c3d-c87ad7f09773"; // 실제 서비스 ID

    public String getLibraryListAsString(int page, int perPage){
        try {
            String encodedKey = URLEncoder.encode(authKey, StandardCharsets.UTF_8);
            String url = String.format("%s/15112922/v1/%s?page=%d&perPage=%d&returnType=%s&serviceKey=%s",
                    baseUrl, serviceId, page, perPage, returnType, encodedKey);

            return restTemplate.getForObject(new URI(url), String.class);
        } catch (Exception e) {
            log.error("Library API 호출 실패 (String)", e);
            throw new GeneralException(ErrorStatus.CULTURE_API_ERROR);
        }
    }

    public LibraryListApiResponse getLibraryListAsXml(int page, int perPage){
        try {
            String encodedKey = URLEncoder.encode(authKey, StandardCharsets.UTF_8);
            String url = String.format("%s/15112922/v1/%s?page=%d&perPage=%d&returnType=%s&serviceKey=%s",
                    baseUrl, serviceId, page, perPage, returnType, encodedKey);

            return restTemplate.getForObject(new URI(url), LibraryListApiResponse.class);
        } catch (Exception e) {
            log.error("Library API 호출 실패 (XML)", e);
            throw new GeneralException(ErrorStatus.CULTURE_API_ERROR);
        }
    }
}
