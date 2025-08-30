package com.akshay.rest.webservices.restful_web_services.filtering;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.converter.json.MappingJacksonValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ser.FilterProvider;
import com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter;
import com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider;

@RestController
public class FilteringController {

	@GetMapping("/filtering")
	public SomeBean filtering() {
		return new SomeBean("value1", "value2", "value3");
	}

	@GetMapping("/filtering-list")
	public List<SomeBean> listOfBean() {
		List<SomeBean> list = new ArrayList<>();
		list.add(new SomeBean("value1", "value2", "value3"));
		list.add(new SomeBean("value4", "value5", "value6"));
		return list;

	}

	@GetMapping("/filtering-dynamic")
	public MappingJacksonValue filteringDynamic() {
		SomeBean someBean = new SomeBean("value1", "value2", "value3");
		// 1. put somebean in mappingjackson value
		MappingJacksonValue mappingjack = new MappingJacksonValue(someBean);

		// 2.get only the value we want to see
		SimpleBeanPropertyFilter simplyBean = SimpleBeanPropertyFilter.filterOutAllExcept("field1", "field3");

		// 3.giving the name of the filter and using on somebean class
		FilterProvider filters = new SimpleFilterProvider().addFilter("simpleBeanFilter", simplyBean);
		// setting filter to object
		mappingjack.setFilters(filters);
		return mappingjack;
	}

	@GetMapping("/filtering-list-dynamic")
	public MappingJacksonValue listOfBeanDynamic() {
		List<SomeBean> list = new ArrayList<>();
		list.add(new SomeBean("value1", "value2", "value3"));
		list.add(new SomeBean("value4", "value5", "value6"));

		// 1. put somebean in mappingjackson value
		MappingJacksonValue mappingjack = new MappingJacksonValue(list);

		// 2.get only the value we want to see
		SimpleBeanPropertyFilter simplyBean = SimpleBeanPropertyFilter.filterOutAllExcept("field1");

		// 3.giving the name of the filter and using on somebean class
		FilterProvider filters = new SimpleFilterProvider().addFilter("simpleBeanFilter", simplyBean);
		// setting filter to object
		mappingjack.setFilters(filters);
		return mappingjack;

	}

}
