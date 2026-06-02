package com.fourgridbackend.fourgrid;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.mybatis.spring.annotation.MapperScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.fourgrid", "com.fourgridbackend.fourgrid"})
@MapperScan("com.fourgrid.mapper")
public class FourgridApplication {

    public static void main(String[] args) {
        SpringApplication.run(FourgridApplication.class, args);
    }

}
