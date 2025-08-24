package com.example.springbootcore.bean;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;





@ConfigurationProperties(prefix = "pig")
//不知道為什麼使用lombok之後  會綁定失敗  在確認哪個版本的lombok部會有衝突 無參建構式會有問題
//ConfigurationProperties 及ConfigurationPropertiesScan 或EnableConfigurationProperties(Pig.class)
//之後  就不用使用@Component  不然會有兩個bean
public class Pig {
	private Long id;
	private String name;
	private Integer age;
	@Override
	public String toString() {
		return "Pig [id=" + id + ", name=" + name + ", age=" + age + "]";
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Integer getAge() {
		return age;
	}
	public void setAge(Integer age) {
		this.age = age;
	}
		
	

}
