package com.wrs.thumbsystem;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.wrs.thumbsystem.mapper")
public class ThumbSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(ThumbSystemApplication.class, args);
    }

}
