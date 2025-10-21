package com.example.photoupload.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Hello World 配置属性
 */
@Data
@Component
@ConfigurationProperties(prefix = "hello")
public class HelloWorldProperties {
    
    /**
     * 默认问候名称
     */
    private String defaultName = "World";
    
    /**
     * 支持的语言列表
     */
    private List<String> supportedLanguages = List.of("zh", "en");
}
