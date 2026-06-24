package com.hm.haziq.week6.SpringSecurity.SecuredApp.advices;
import lombok.*;
import org.springframework.http.HttpStatus;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
public class APIError {
    private String message;
    private HttpStatus httpStatus;
    private List<String> subErrors;

    public APIError(String localizedMessage, HttpStatus httpStatus) {
        this.message = localizedMessage;
        this.httpStatus = httpStatus;
    }
}
