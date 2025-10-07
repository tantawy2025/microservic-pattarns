package com.example.gateway.filters;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
@Order(1)
public class LoggingGlobalFilter implements GlobalFilter {

    public static final Logger logger = LoggerFactory.getLogger(LoggingGlobalFilter.class);

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

        // Log BEFORE request goes to downstream services
        logger.info(">>> Incoming request: {} {}",
                exchange.getRequest().getMethod(),
                exchange.getRequest().getURI());


        // chain.filter(exchange) passes request to next filter (and backend)
        // then `then(Mono.fromRunnable(...))` executes AFTER response comes back
        return chain.filter(exchange)
                .then(Mono.fromRunnable(() -> {
                    // Log AFTER response has returned
                    logger.info("<<< Response status: {}", exchange.getResponse().getStatusCode());
                }));
    }
}
