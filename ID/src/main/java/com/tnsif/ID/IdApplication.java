package com.tnsif.ID;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class IdApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext var = SpringApplication.run(IdApplication.class, args);
		
		Shop s1=var.getBean(Shop.class);
		s1.ordering();
		Customer1 C1=var.getBean(Customer1.class);
		C1.order();
	}

}
