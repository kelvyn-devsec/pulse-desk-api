package dev.kelvyn.pulsedesk_api.core.exception;

import java.time.Instant;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ExceptionResponse {
    private String message;
    private Instant timeStamp;

    @Builder
    public ExceptionResponse(String message){
        this.message = message;
        this.timeStamp = Instant.now();
    }
}
