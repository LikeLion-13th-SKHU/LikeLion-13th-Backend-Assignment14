package com.likelion.assignment14.library.client;

import com.likelion.assignment14.global.code.status.ErrorStatus;
import com.likelion.assignment14.global.exception.GeneralException;
import com.likelion.assignment14.library.api.dto.response.GgPopularBookListApiResponse;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Unmarshaller;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.io.StringReader;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Component
@RequiredArgsConstructor
@Slf4j
public class GgPopularBookApiClient {

    private final RestTemplate restTemplate;

    @Value("${library.api.base-url}")
    private String baseUrl;

    @Value("${library.api.auth-key}")
    private String authKey;

    private HttpEntity<Void> buildHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.add("User-Agent", "Mozilla/5.0");
        return new HttpEntity<>(headers);
    }

    public String getBooksAsString(int pageNo, int pageSize) {
        String key = URLEncoder.encode(authKey, StandardCharsets.UTF_8);

        String url = String.format(
                "%s?KEY=%s&Type=xml&pIndex=%d&pSize=%d",
                baseUrl, key, pageNo, pageSize
        );

        try {
            ResponseEntity<String> response =
                    restTemplate.exchange(new URI(url), HttpMethod.GET, buildHeaders(), String.class);

            return response.getBody();
        } catch (Exception e) {
            log.error("경기도 인기대출도서 API 호출 실패 (RAW)", e);
            throw new GeneralException(ErrorStatus.CULTURE_API_ERROR);
        }
    }

    public GgPopularBookListApiResponse getBooks(int pageNo, int pageSize) {

        try {
            String xml = getBooksAsString(pageNo, pageSize);

            JAXBContext context = JAXBContext.newInstance(GgPopularBookListApiResponse.class);
            Unmarshaller unmarshaller = context.createUnmarshaller();

            return (GgPopularBookListApiResponse)
                    unmarshaller.unmarshal(new StringReader(xml));

        } catch (JAXBException e) {
            log.error("경기도 인기대출도서 XML 파싱 실패", e);
            throw new GeneralException(ErrorStatus.CULTURE_API_ERROR);
        }
    }
}
