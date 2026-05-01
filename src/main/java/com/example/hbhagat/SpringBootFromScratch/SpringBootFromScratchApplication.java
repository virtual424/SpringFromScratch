package com.example.hbhagat.SpringBootFromScratch;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.tomcat.servlet.TomcatServletWebServerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.DispatcherServlet;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

//@SpringBootApplication
@Configuration
@EnableWebMvc
public class SpringBootFromScratchApplication {

	@Bean
	DispatcherServlet dispatcherServlet(){return new DispatcherServlet();}

	@Bean
	TomcatServletWebServerFactory servletContainerFactory(){
		return new TomcatServletWebServerFactory();
	}

	public static void main(String[] args) {

		SpringApplication.run(SpringBootFromScratchApplication.class, args);
	}

	@RestController
	class HelloController{

		@RequestMapping("/")
		public String hello(){
			return "Hello World";
		}
	}

}


