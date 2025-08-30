package com.akshay.rest.webservices.restful_web_services.versioning;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VersioningPersonController {

	@GetMapping("/v1/person")
	public PersonV1 firstVersion() {
		return new PersonV1("Akshay");
	}

	@GetMapping("/v2/person")
	public PersonV2 secondVersion() {
		return new PersonV2("Akshay", "Patil");
	}

//	@GetMapping("/person")
//	public Object getPerson(@RequestParam("version") int version) {
//	    if (version == 1) {
//	        return new PersonV1("Bob Charlie");
//	    } else if (version == 2) {
//	        return new PersonV2("Bob", "Charlie");
//	    }
//	    return null;
//	}

	@GetMapping(value = "/person", params = "version=1")
	public PersonV1 firstV1RequestParam() {
		return new PersonV1("Bob");
	}

	@GetMapping(value = "/person", params = "version=2")
	public PersonV2 firstV2RequestParam() {
		return new PersonV2("Bob", "Patil");
	}

	@GetMapping(value = "/person", headers = "X-API-VERSION=1")
	public PersonV1 firstV1Header() {
		return new PersonV1("Bob");
	}

	@GetMapping(value = "/person", headers = "X-API-VERSION=2")
	public PersonV2 firstV2Header() {
		return new PersonV2("Bob", "Patil");
	}

	@GetMapping(value = "/person", produces = "application/vnd.company.app-v1+json")
	public PersonV1 firstV1Accept() {
		return new PersonV1("Bob");
	}

	@GetMapping(value = "/person", produces = "application/vnd.company.app-v2+json")
	public PersonV2 firstV2Accept() {
		return new PersonV2("Bob", "Patil");
	}
}
