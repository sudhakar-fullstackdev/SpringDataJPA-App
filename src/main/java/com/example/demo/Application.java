package com.example.demo;

import org.springframework.boot.SpringApplication;
import com.example.service.UserInfoService;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;


@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
		UserInfoService service = context.getBean(UserInfoService.class);
		service.saveUserInfo();
	}

}
