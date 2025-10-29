package com.study.securin;

import com.study.securin.service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SecurinApplication implements CommandLineRunner {
	@Autowired
	private UsersService usersService;

	public static void main(String[] args) {
		SpringApplication.run(SecurinApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
//		usersService.importUsersFromJson();
//		usersService.saveProducts();
	}
}
