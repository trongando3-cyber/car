package com.pc;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@MapperScan("com.pc.mapper")
@EnableFeignClients(basePackages = "com.pc.api")
public class userCenterApplication {
    public static void main(String[] args) {
        SpringApplication.run(userCenterApplication.class,args);
    }
}
