package com.bichri.exceptions;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public class ProviderAPIException extends RuntimeException {
    private HttpStatus httpStatus;
    private String message;
}
