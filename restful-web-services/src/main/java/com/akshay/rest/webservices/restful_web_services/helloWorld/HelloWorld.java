package com.akshay.rest.webservices.restful_web_services.helloWorld;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

//@RestController
public class HelloWorld {

//	@RequestMapping(value = "/hello-world", method = RequestMethod.GET)
//	public String text() {
//		return "HelloWorld";
//	}

	@GetMapping(value = "/hello-world")
	public String text() {
		return "HelloWorld";
	}

	// getting beans to get json response
	@GetMapping("/hello-world-bean")
	public HelloWorldBean helloWorldBean() {
		return new HelloWorldBean("Hello World Bean");
	}

	@GetMapping("/hello-world-bean/path-variable/{name}")
	public HelloWorldBean helloWorldBeanPathVariable(@PathVariable String name) {
		return new HelloWorldBean("Hello World Bean " + name);
	}

}
