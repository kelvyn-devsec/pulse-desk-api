package dev.kelvyn.pulsedesk_api.core.exception.custom;

public class NotFoundException extends RuntimeException{
    public NotFoundException(String message){
        super(message);
    }
}
