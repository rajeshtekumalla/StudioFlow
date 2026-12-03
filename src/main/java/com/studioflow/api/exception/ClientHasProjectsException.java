package com.studioflow.api.exception;
public class ClientHasProjectsException extends RuntimeException { public ClientHasProjectsException(Long id){super("Client '"+id+"' cannot be deleted because projects are linked to it");} }
