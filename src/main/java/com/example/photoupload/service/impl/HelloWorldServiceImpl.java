package com.example.photoupload.service.impl;

import com.example.photoupload.config.AppProperties;
import com.example.photoupload.config.HelloWorldProperties;
import com.example.photoupload.dto.HelloWorldData;
import com.example.photoupload.service.HelloWorldService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Hello World 服务实现类
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class HelloWorldServiceImpl implements HelloWorldService {

    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    private final HelloWorldProperties helloWorldProperties;
    private final AppProperties appProperties;

    @Override
    public HelloWorldData generateGreeting(String name, String lang) {
        // 处理默认值
        String targetName = (name == null || name.trim().isEmpty()) 
            ? helloWorldProperties.getDefaultName() 
            : name.trim();
        
        String targetLang = (lang == null || lang.trim().isEmpty()) 
            ? "zh" 
            : lang.trim().toLowerCase();
        
        // 验证语言是否支持,不支持则使用默认语言
        if (!helloWorldProperties.getSupportedLanguages().contains(targetLang)) {
            log.warn("不支持的语言代码: {}, 使用默认语言 zh", targetLang);
            targetLang = "zh";
        }
        
        // 验证名称长度
        if (targetName.length() > 50) {
            throw new IllegalArgumentException("参数 name 长度不能超过50个字符");
        }
        
        // 生成问候语
        String greeting = generateGreetingMessage(targetName, targetLang);
        
        // 获取系统信息
        String version = appProperties.getVersion();
        String serverTime = LocalDateTime.now().format(TIME_FORMATTER);
        
        log.info("生成问候语: {}, 语言: {}, 版本: {}", greeting, targetLang, version);
        
        return new HelloWorldData(greeting, version, serverTime);
    }
    
    /**
     * 根据语言生成问候消息
     *
     * @param name 名称
     * @param lang 语言代码
     * @return 问候消息
     */
    private String generateGreetingMessage(String name, String lang) {
        return switch (lang) {
            case "en" -> "Hello, " + name + "!";
            case "zh" -> "你好," + name + "!";
            default -> "你好," + name + "!";
        };
    }
}
