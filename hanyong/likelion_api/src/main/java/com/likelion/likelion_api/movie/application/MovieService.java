package com.likelion.likelion_api.movie.application;

import com.likelion.likelion_api.movie.api.dto.response.MovieListApiResponse;
import com.likelion.likelion_api.movie.client.MovieApiClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly =true)
public class MovieService {
    private final MovieApiClient movieApiClient;

    public String getMovieEventsRaw(int page, int size){
        return movieApiClient.getMovieEventsAsString(page, size);
    }

    public MovieListApiResponse getMovieEventsFromApi(int page, int size){
        return movieApiClient.getMovieEvents(page, size);
    }

    public MovieListApiResponse getMovieByTitle(int page, int size, String title){
        return movieApiClient.getMovieByTitle(page, size, title);
    }
}
