package com.example.springbootcore;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.ImportResource;

import com.example.springbootcore.bean.*;

@ImportResource("classpath:ioc.xml")
@SpringBootApplication
@ConfigurationPropertiesScan
public class SpringbootcoreApplication {

	public static void main(String[] args) {
		var ioc = SpringApplication.run(SpringbootcoreApplication.class, args);
		Pig pig = ioc.getBean(Pig.class);
        System.out.println("pig: "+pig);
        for (String s : ioc.getBeanNamesForType(User.class)) {
            System.out.println("user: "+s);
   
        }
        var user = ioc.getBean(User.class);
        System.out.println("user: "+user);
        for (String s : ioc.getBeanNamesForType(Cat.class)) {
            System.out.println("cat: "+s);
 
        }
        var cat = ioc.getBean("cat02");
        System.out.println("cat02: "+cat);
        cat = ioc.getBean("cat03");
        System.out.println("cat03: "+cat);

	}

}
