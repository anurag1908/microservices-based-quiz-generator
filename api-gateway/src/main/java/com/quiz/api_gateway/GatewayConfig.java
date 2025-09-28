package com.quiz.api_gateway;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("category-service", route -> route.path("/category/**")
                        .filters(filter->
                                filter.rewritePath("/category/?(?<remaining>.*)","/${remaining}")
                                        .circuitBreaker(cb->cb.setName("categoryServiceCircuitBreaker")
                                                .setFallbackUri("forward:/categoryFallback"))

                        )
                        .uri("lb://CATEGORY-SERVICE")
                )
                .route("quiz-service", route -> route.path("/quiz/**")
                        .filters(filter->
                                filter.rewritePath("/quiz/?(?<remaining>.*)","/${remaining}")
                                        .retry(retry->retry.setRetries(3)
                                                .setBackoff(Duration.ofMillis(50),Duration.ofMillis(600),2,true))

                        )
                        .uri("lb://QUIZ-SERVICE")
                )

                .build();
    }
}
