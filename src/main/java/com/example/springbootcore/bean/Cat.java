package com.example.springbootcore.bean;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Component("cat03")
//如果只有cat02 就不用寫@Component 會自動用@Configuration類下的@bean 方法去生成一個bean
//@Component("cat04") 會出現No bean named 'cat03' available 會無法自動注入
public class Cat {
	private Long id;
    private String name;
    
    @Autowired
    public Cat(@Value("${cat03.id}") Long id,
            @Value("${cat03.name}") String name) {
     this.id = id;
     this.name = name;    
    }
    
    
    
    public Cat() {
		super();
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

	@Override
	public String toString() {
		return "Cat [id=" + id + ", name=" + name + "]";
	}
    
}
