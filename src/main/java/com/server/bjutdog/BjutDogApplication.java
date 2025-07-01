package com.server.bjutdog;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 校园点餐系统主启动类
 */
@SpringBootApplication
public class BjutDogApplication {

    public static void main(String[] args) {
        SpringApplication.run(BjutDogApplication.class, args);
        System.out.println("===========================================");
        System.out.println("校园点餐系统后端启动成功！");
        System.out.println("访问地址：http://localhost:8080/api");
        System.out.println("===========================================");
    }
}
