package com.bcad.framework.template.logging.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CreateLoggingRequest {
    private String traceId;
    private String httpMethod;
    private String endpoint;
    private String requestPayload;
    private String responsePayload;
    private String statusTransaction;
    private String errorMessage;
    private String actor;
    private LocalDateTime localDateTime;

}
