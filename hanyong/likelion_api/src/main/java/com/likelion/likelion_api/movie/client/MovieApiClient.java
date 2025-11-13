package com.likelion.likelion_api.movie.client;

import com.likelion.likelion_api.global.code.status.ErrorStatus;
import com.likelion.likelion_api.global.exception.GeneralException;
import com.likelion.likelion_api.movie.api.dto.response.MovieListApiResponse;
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
public class MovieApiClient {

    private final RestTemplate restTemplate;

    @Value("${movie.api.base-url}") //API 시작 주소
    private String baseUrl;

    @Value("${movie.api.auth-key}") //공공데이터 포털에서 받은 인증키
    private String authKey;

    //디버깅용, API 호출하고 응답을 문자열 그대로 반환하는 메서드
    public String getMovieEventsAsString(int pageNo, int numOfRows){
        String encodedKey = authKey;

        //String.format을 사용해 API 요청 URL을 동적으로 조합
        String url = String.format("%s/movie_search?serviceKey=%s&pageNo=%d&numOfRows=%d", baseUrl, encodedKey, pageNo, numOfRows);

        try{
            /*
            1. new URI(url) = 조립된 URL로 URI 객체를 생성
            2. restTemplate.getForObject = GET요청
            3. 응답을 JAXB가 자동으로 MovieListApiResponse.class 객체로 변환 후 받기
             */
            return restTemplate.getForObject(new URI(url), String.class);
        }catch (Exception e){
            //API 호출 중 예외가 있으면 로그 남긴다
            log.error("Movie API 호출 실패 (String)", e);
            throw new GeneralException(ErrorStatus.MOVIE_API_ERROR);
        }
    }

    //API 호출하고 응답을 MovieListApiResponse Dto 객체로 자동 파싱해서 반환하는 메소드
    public MovieListApiResponse getMovieEvents(int pageNo, int numOfRows){
        String encodedKey = authKey;

        //String.format을 사용해 API 요청 URL을 동적으로 조합
        String url = String.format("%s/movie_search?serviceKey=%s&pageNo=%d&numOfRows=%d", baseUrl, encodedKey, pageNo, numOfRows);

        try{
            return restTemplate.getForObject(new URI(url), MovieListApiResponse.class);
        }catch (Exception e){
            log.error("Movie API 호출 실패 (String)", e);
            throw new GeneralException(ErrorStatus.MOVIE_API_ERROR);
        }
    }

    // 영화 제목으로 상세 조회
    public MovieListApiResponse getMovieByTitle(int pageNo, int numOfRows, String title) {
        String encodedKey = authKey;
        // 제목 한글 인코딩
        String encodedTitle = URLEncoder.encode(title, StandardCharsets.UTF_8);

        String url = String.format("%s/movie_search?serviceKey=%s&pageNo=%d&numOfRows=%d&title=%s",
                baseUrl, encodedKey, pageNo ,numOfRows, encodedTitle);

        try {
            // XML 응답을 JAXB DTO로 자동 파싱
            return restTemplate.getForObject(new URI(url), MovieListApiResponse.class);
        } catch (Exception e) {
            log.error("영화 제목으로 상세 조회 실패", e);
            throw new GeneralException(ErrorStatus.MOVIE_API_ERROR);
        }
    }

}
