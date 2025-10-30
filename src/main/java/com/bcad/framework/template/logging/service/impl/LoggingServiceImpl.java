package com.bcad.framework.template.logging.service.impl;

import com.bcad.framework.template.logging.dto.request.CreateLoggingRequest;
import com.bcad.framework.template.logging.dto.response.BaseResponse;
import com.bcad.framework.template.logging.repository.LoggingRepository;
import com.bcad.framework.template.logging.service.LoggingService;
import com.bcad.framework.template.logging.transform.LoggingActivityTransform;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
@Slf4j
public class LoggingServiceImpl implements LoggingService {

    private final LoggingRepository loggingRepository;
    private final LoggingActivityTransform loggingActivityTransform;

    @Override
    public Mono<BaseResponse> createLogActivity(CreateLoggingRequest request, ServerWebExchange exchange) {
        log.info("[START] createLogActivity with method " + exchange.getRequest().getMethod() + " on endpoint " + exchange.getRequest().getURI().getPath() + " with payload {}", request);
        return loggingRepository.save(loggingActivityTransform.transformActivityLog(request))
                .flatMap(v -> {
                    log.info("[END] createLogActivity");
                    return Mono.just(loggingActivityTransform.transformLogResponse(request, exchange));
                })
                .doOnError(e -> log.error("[ERROR] createLogActivity", e));

    }

}
