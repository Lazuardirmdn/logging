package com.bcad.framework.template.logging.transform;

import com.bcad.framework.template.logging.constant.ErrorConstant;
import com.bcad.framework.template.logging.dto.request.CreateLoggingRequest;
import com.bcad.framework.template.logging.dto.response.BaseResponse;
import com.bcad.framework.template.logging.model.LoggingActivity;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.springframework.web.server.ServerWebExchange;

import java.time.LocalDateTime;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface LoggingActivityTransform {

    default BaseResponse transformLogResponse(CreateLoggingRequest request, ServerWebExchange exchange){
        BaseResponse response = new BaseResponse();
        BaseResponse.DetailResponse detailResponse = new BaseResponse.DetailResponse();
        detailResponse.setCode(ErrorConstant.SUCCESS.getCode());
        detailResponse.setMessage(ErrorConstant.SUCCESS.getMessage());

        response.setDetailResponse(detailResponse);
        response.setFailure(false);
        response.setPath(exchange.getRequest().getURI().getPath());
        response.setTimestamp(LocalDateTime.now());
        return response;
    }

    default LoggingActivity transformActivityLog(CreateLoggingRequest request){
        LoggingActivity activity = new LoggingActivity();
        activity.setRequestPayload(request.getRequestPayload());
        activity.setResponsePayload(request.getResponsePayload());
        activity.setStatusTransaction(request.getStatusTransaction());
        activity.setHttpMethod(request.getHttpMethod());
        activity.setErrorMessage(request.getErrorMessage());
        activity.setActor(request.getActor());
        activity.setDateTime(request.getLocalDateTime());
        activity.setTraceId(request.getTraceId());
        activity.setEndpoint(request.getEndpoint());
        return activity;
    }
}
