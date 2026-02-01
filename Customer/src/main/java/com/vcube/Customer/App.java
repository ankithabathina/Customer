package com.vcube.Customer;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        ApplicationContext context= new ClassPathXmlApplicationContext("Beans.xml");
       Customer c=(Customer)context.getBean("c");
       System.out.println(c.cid);
       System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@");
       Customer c1=(Customer)context.getBean("c1");
       System.out.println(c1.cid);
       System.out.println(c1.cname);
       System.out.println("*****************************");
       Customer c2=(Customer)context.getBean("c2");
       System.out.println(c2.cid);
       System.out.println(c2.cname);
       System.out.println(c2.email); 
       System.out.println("######################");
       Customer c3=(Customer)context.getBean("c3");
       System.out.println(c3.cid);
       System.out.println(c3.cname);
       System.out.println(c3.email); 
       System.out.println(c3.phone);
       System.out.println("&&&&&&&&&&&&&&&&&&&&&&&&&&");
       Customer c4=(Customer)context.getBean("c4");
       System.out.println(c4.cid);
       System.out.println(c4.cname);
       System.out.println(c4.email);
       System.out.println(c4.phone);
       System.out.println(c4.address);
    }
}
