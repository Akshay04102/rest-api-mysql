package com.akshay.rest.webservices.restful_web_services.versioning;

public class PersonV2 {
	private String firstName;
	private String LastName;

	public PersonV2(String firstName, String lastName) {
		super();
		this.firstName = firstName;
		LastName = lastName;
	}

	@Override
	public String toString() {
		return "PersonV2 [firstName=" + firstName + ", LastName=" + LastName + "]";
	}

	public String getFirstName() {
		return firstName;
	}

	public String getLastName() {
		return LastName;
	}

}
