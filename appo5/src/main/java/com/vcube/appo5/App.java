package com.vcube.appo5;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        ApplicationContext context= new ClassPathXmlApplicationContext("beans.xml");
        Student st=(Student) context.getBean("s2");
        System.out.println(st.getId());
        System.out.println(st.getEmail());
        System.out.println(st.getName());
        
    }
}
