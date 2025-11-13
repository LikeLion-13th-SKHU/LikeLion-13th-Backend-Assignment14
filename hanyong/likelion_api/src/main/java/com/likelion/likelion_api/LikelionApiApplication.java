package com.likelion.likelion_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {
        DataSourceAutoConfiguration.class
})
public class LikelionApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(LikelionApiApplication.class, args);
    }

}
