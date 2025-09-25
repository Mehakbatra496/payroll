package com.example.pyroll;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication // (componentScan)
public class PyrollApplication {

	public static void main(String[] args) {
		System.out.println("Hello Pyroll");
		SpringApplication.run(PyrollApplication.class, args);
	}

}
