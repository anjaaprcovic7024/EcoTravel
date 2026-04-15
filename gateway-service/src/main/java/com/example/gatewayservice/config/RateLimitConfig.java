package com.example.gatewayservice.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "ratelimit")
@RefreshScope
@Getter
@Setter
public class RateLimitConfig {
    private int maxRequests = 100;
    private long windowMs = 60000;
}
