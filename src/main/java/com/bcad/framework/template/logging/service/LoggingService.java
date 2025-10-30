package com.bcad.framework.template.logging.service;

import com.bcad.framework.template.logging.dto.request.CreateLoggingRequest;
import com.bcad.framework.template.logging.dto.response.BaseResponse;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

public interface LoggingService {
    Mono<BaseResponse> createLogActivity(CreateLoggingRequest request, ServerWebExchange exchange);
}
