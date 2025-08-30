package com.akshay.rest.webservices.restful_web_services.exception;

import java.time.LocalDateTime;

public class ErrorDetails {
	private LocalDateTime time;
	private String messages;
	private String details;

	public ErrorDetails(LocalDateTime time, String messages, String details) {
		super();
		this.time = time;
		this.messages = messages;
		this.details = details;
	}

	public LocalDateTime getTime() {
		return time;
	}

	public void setTime(LocalDateTime time) {
		this.time = time;
	}

	public String getMessages() {
		return messages;
	}

	public void setMessages(String messages) {
		this.messages = messages;
	}

	public String getDetails() {
		return details;
	}

	public void setDetails(String details) {
		this.details = details;
	}

	@Override
	public String toString() {
		return "ErrorDetails [time=" + time + ", messages=" + messages + ", details=" + details + "]";
	}

}
