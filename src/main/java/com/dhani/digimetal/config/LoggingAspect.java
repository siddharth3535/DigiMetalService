package com.dhani.digimetal.config;

import com.dhani.digimetal.util.MaskingUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class LoggingAspect {

    private final ObjectMapper objectMapper;

    public LoggingAspect(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    /**
     * Intercepts all methods inside the Controller package.
     */
    @Around("execution(* com.dhani.digimetal.controller..*(..))")
    public Object profileControllerMethods(ProceedingJoinPoint pjp) throws Throwable {
        return handleProfile(pjp, "ControllerAPI");
    }

    /**
     * Intercepts all methods inside the Augmont Provider Implementation.
     * This traces exactly how long actual Augmont API calls take and logs payloads.
     */
    @Around("execution(* com.dhani.digimetal.provider.augmont.AugmontProviderImpl.*(..))")
    public Object profileProviderMethods(ProceedingJoinPoint pjp) throws Throwable {
        return handleProfile(pjp, "AugmontIntegrationAPI");
    }

    private Object handleProfile(ProceedingJoinPoint pjp, String type) throws Throwable {
        MethodSignature signature = (MethodSignature) pjp.getSignature();
        String methodName = signature.getDeclaringType().getSimpleName() + "." + signature.getName();
        
        // Log Request
        String requestPayload = serializeArguments(pjp.getArgs());
        String maskedRequest = MaskingUtil.maskPayload(requestPayload);
        log.info("[{}] START: {} | Request: {}", type, methodName, maskedRequest);

        long start = System.currentTimeMillis();
        Object result;
        try {
            result = pjp.proceed();
        } catch (Throwable e) {
            long executionTime = System.currentTimeMillis() - start;
            log.error("[{}] ERROR: {} | Execution Time: {}ms | Exception: {}", type, methodName, executionTime, e.getMessage());
            throw e;
        }

        long executionTime = System.currentTimeMillis() - start;
        
        // Log Response
        String responsePayload = serializeObject(result);
        String maskedResponse = MaskingUtil.maskPayload(responsePayload);
        log.info("[{}] END: {} | Execution Time: {}ms | Response: {}", type, methodName, executionTime, maskedResponse);

        return result;
    }

    private String serializeArguments(Object[] args) {
        if (args == null || args.length == 0) {
            return "{}";
        }
        try {
            return objectMapper.writeValueAsString(args);
        } catch (JsonProcessingException e) {
            log.warn("Failed to serialize method arguments for logging", e);
            return "[Unserializable Args]";
        }
    }

    private String serializeObject(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return objectMapper.writeValueAsString(obj);
        } catch (JsonProcessingException e) {
            log.warn("Failed to serialize response object for logging", e);
            return "[Unserializable Object]";
        }
    }
}
