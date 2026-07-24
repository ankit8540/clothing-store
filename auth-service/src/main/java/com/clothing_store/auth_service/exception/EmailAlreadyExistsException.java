package com.clothing_store.auth_service.exception;

import jakarta.validation.constraints.Email;

public class EmailAlreadyExistsException  extends RuntimeException {
    public EmailAlreadyExistsException(String message) {
        super(message);
    }
}
