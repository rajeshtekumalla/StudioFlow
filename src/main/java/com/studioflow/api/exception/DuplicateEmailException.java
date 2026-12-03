package com.studioflow.api.exception;
public class DuplicateEmailException extends RuntimeException { public DuplicateEmailException(String email){super("A client with email '"+email+"' already exists");} }
