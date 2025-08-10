package com.example.jenkinsdemo;

import org.springframework.stereotype.Component;

@Component
public class JenkinsCalculator {

	public int addition(int a, int b) {
		return a+b;
		
	}
	
	public int subtruction(int a, int b) {

		return a-b;
	}

}
