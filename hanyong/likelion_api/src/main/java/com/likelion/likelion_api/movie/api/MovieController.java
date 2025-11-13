package com.likelion.likelion_api.movie.api;

import com.likelion.likelion_api.global.code.dto.ApiResponse;
import com.likelion.likelion_api.movie.api.dto.response.MovieListApiResponse;
import com.likelion.likelion_api.movie.application.MovieService;
import com.likelion.likelion_api.movie.client.MovieApiClient;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/movie")
@RequiredArgsConstructor
public class MovieController {

    private final MovieService movieService;

    @GetMapping("/from-api")
    public ResponseEntity<ApiResponse<MovieListApiResponse>>getMovieFromApi(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "5") int size){
        MovieListApiResponse response = movieService.getMovieEventsFromApi(page, size);
        return ResponseEntity.ok(ApiResponse.onSuccess(response));
    }

    @GetMapping("/raw")
    public ResponseEntity<String> getMovieRaw(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "5") int size){

        String response = movieService.getMovieEventsRaw(page, size);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/detail")
    public ResponseEntity<ApiResponse<MovieListApiResponse>> getMovielByTitle(
            @RequestParam(defaultValue = "1")int page,
            @RequestParam(defaultValue = "1")int size,
            @RequestParam String title) {

        MovieListApiResponse response = movieService.getMovieByTitle(page, size, title);
        return ResponseEntity.ok(ApiResponse.onSuccess(response));
    }


}
