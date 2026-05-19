package com.ordering.food.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class UserNotFoundException extends RuntimeException {
   /**
	 * 
	 */
	private static final long serialVersionUID = 3661511062432506436L;

public UserNotFoundException(String message) {
       super(message);
   }

   public UserNotFoundException(String message, Throwable cause) {
       super(message, cause);
   }

   public UserNotFoundException(Long id) {
       super("User not found with id: " + id);
   }
}