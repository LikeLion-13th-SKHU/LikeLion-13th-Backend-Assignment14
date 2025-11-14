package com.likelion.assignment14.library.application;

import com.likelion.assignment14.library.api.dto.response.CultureListApiResponse;
import com.likelion.assignment14.library.client.CultureApiClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CultureService {

}
