package com.spring.pack;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class StudentClass {

	public static void main(String[] args) {
		ApplicationContext context= new ClassPathXmlApplicationContext("beans.xml");
		
		Student s1=(Student) context.getBean("s1");
		
		System.out.println(s1.getAge());
		System.out.println(s1.getEmail());
		System.out.println(s1.getId());
		System.out.println(s1.getName());
		

	}

}
