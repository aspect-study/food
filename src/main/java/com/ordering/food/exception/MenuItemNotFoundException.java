package com.ordering.food.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class MenuItemNotFoundException extends RuntimeException {
   /**
	 * 
	 */
	private static final long serialVersionUID = -5058406242312054869L;

public MenuItemNotFoundException(String message) {
       super(message);
   }

   public MenuItemNotFoundException(String message, Throwable cause) {
       super(message, cause);
   }

   public MenuItemNotFoundException(Long id) {
       super("Menu item not found with id: " + id);
   }
}
