package com.appsoft.springproject.utils;

import org.springframework.http.HttpStatus;

import lombok.Builder;
import lombok.Data;
@Data
@Builder
public class ResponseMessage {
	
	private String message;
	private boolean success;
	private HttpStatus status;

}
