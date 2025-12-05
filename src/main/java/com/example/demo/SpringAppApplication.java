package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringAppApplication {

	public static void main(String[] args) {
		ApplicationContext ac = SpringApplication.run(SpringAppApplication.class, args);
		
		Student s = ac.getBean(Student.class);
		
		s.introduce();
	}

}
