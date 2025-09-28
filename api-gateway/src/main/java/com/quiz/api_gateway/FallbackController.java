package com.quiz.api_gateway;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;


@RestController
@RequestMapping
public class FallbackController {

    @GetMapping("/categoryFallback")
    public Mono<String> categoryServiceFallback() {
        return Mono.just("Category Service is down. Please try again later.");
    }
}
