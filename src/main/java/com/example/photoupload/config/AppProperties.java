package com.example.photoupload.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 应用配置属性
 */
@Data
@Component
@ConfigurationProperties(prefix = "app")
public class AppProperties {
    
    /**
     * 应用版本号
     */
    private String version = "1.0.0";
    
    /**
     * 应用名称
     */
    private String name = "Photo Upload System";
}
