package com.example.demo;

import org.springframework.stereotype.Component;


@Component
public class Student {

		String name = "Srinadh";
		
		void introduce() {
			System.out.println("My name is: " + name);
		}
}
