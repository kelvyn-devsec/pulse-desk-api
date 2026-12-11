package dev.kelvyn.pulsedesk_api.core.exception.custom;

public class InvalidStateTransitionException extends RuntimeException{
    public InvalidStateTransitionException(String message){
        super(message);
    }
}
