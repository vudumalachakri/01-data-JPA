package com.jpa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.jpa.service.UserService;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context =SpringApplication.run(Application.class, args);
		
		
		UserService bean = context.getBean(UserService.class);

		//bean.saveUser();

		// bean.getUserById(1);

		//bean.getAllUsers();

		// bean.callFindByMethods();

		// bean.executeNativeQueries();

		// bean.executeHQL();
		
		
		bean.callByAge(45);
	}

	}


