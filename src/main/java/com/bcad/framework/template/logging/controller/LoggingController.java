package com.bcad.framework.template.logging.controller;

import com.bcad.framework.template.logging.dto.request.CreateLoggingRequest;
import com.bcad.framework.template.logging.dto.response.BaseResponse;
import com.bcad.framework.template.logging.service.LoggingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class LoggingController {

    private final LoggingService loggingService;

    @PostMapping("/create-log-activity")
    public Mono<BaseResponse> createLogActivity(@RequestBody  CreateLoggingRequest request, ServerWebExchange exchange){
        return loggingService.createLogActivity(request, exchange);
    }
}
