package com.honeywell.l1problem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class L1problemApplication {

	public static void main(String[] args) {
		SpringApplication.run(L1problemApplication.class, args);
	}

}
