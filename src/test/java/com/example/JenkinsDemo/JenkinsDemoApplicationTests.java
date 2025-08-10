package com.example.JenkinsDemo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.jenkinsdemo.JenkinsCalculator;


@SpringBootTest
class JenkinsDemoApplicationTests {

	@Autowired
	JenkinsCalculator jenkinsCalculator;

	
	@Test
	void contextLoads() {
		// context load test
	}
	
	@Test
	void additionTest() {
		
		assertEquals(7,jenkinsCalculator.addition(2,5));		
	}
	

	@Test
	void subtructionTest() {
		
		assertEquals(3,jenkinsCalculator.subtruction(5,2));		
	}
	
}
