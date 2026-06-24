package com.hm.haziq.week6.SpringSecurity.SecuredApp.advices;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class APIResponse<T> {


    // @JsonFormat(pattern = "HH:mm:ss dd-MM-YYYY")
    private LocalDateTime timestamp;
    private T data;
    private APIError error;

    public APIResponse() {
        this.timestamp = LocalDateTime.now();
    }

    public APIResponse(T data) {
        this();
        this.data = data;
    }

    public APIResponse(APIError error) {
        this();
        this.error = error;
    }
}
