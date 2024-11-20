package com.gosh.dev.api;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.*;

import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import reactor.core.publisher.Mono;

@Log4j2
@Component
public class ApiHandler {

    @Value("${server.port}")
    private String serverPort;

    @Value("${spring.application.name}")
    private String serviceName;

    public Mono<ServerResponse> handler1(ServerRequest request) {
        log.info("Server Port: {}, Service Name: {}", serverPort, serviceName);

        Map<String, Object> responseMqp = new HashMap();
        responseMqp.put("method", "handler1");
        responseMqp.put("serverPort", serverPort);
        responseMqp.put("serviceName", serviceName);
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(Mono.just(responseMqp), Object.class);
    }

    public Mono<ServerResponse> handler2(ServerRequest request) {
        log.info("Server Port: {}, Service Name: {}", serverPort, serviceName);

        Map<String, Object> responseMqp = new HashMap<>();
        responseMqp.put("method", "handler2");
        responseMqp.put("serverPort", serverPort);
        responseMqp.put("serviceName", serviceName);
        ExecutorService executorService = new ThreadPoolExecutor(
                10, // core pool size
                10, // maximum pool size
                0L, // keep-alive time
                TimeUnit.MILLISECONDS, // keep-alive time unit
                new LinkedBlockingQueue<>() // work queue
        );
        executorService.submit(new Worker());
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(Mono.just(responseMqp), Object.class);
    }

    @CircuitBreaker(name = "apiService", fallbackMethod = "fallback")
    public Mono<ServerResponse> error2(ServerRequest request) throws Exception {
        log.info("Server Port: {}, Service Name: {}", serverPort, serviceName);

        throw new RuntimeException("RuntimeException");
    }

    public Mono<String> fallback(Throwable throwable) {
        log.info("fallback");

        return Mono.just("Fallback: Service is temporarily unavailable.");
    }
}