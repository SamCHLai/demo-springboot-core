package com.example.springbootcore.config;

import org.springframework.boot.SpringBootConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.example.springbootcore.bean.Cat;

@Configuration
//@SpringBootConfiguration
public class AppConfig   {
 	@Bean("cat02") //替代以前的Bean標籤。 组件在容器中的名字默認是方法名，可以直接修改注解的值
// 	@Bean
    public Cat cat01(){
        var cat = new Cat();
        cat.setId(1L);
        cat.setName("mi");
        return cat;
    }
 	
 	
}
