package com.example.photoupload.controller;

import com.example.photoupload.common.ApiResponse;
import com.example.photoupload.dto.HelloWorldData;
import com.example.photoupload.service.HelloWorldService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Hello World REST 控制器
 */
@Slf4j
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Tag(name = "Hello World API", description = "系统基础接口")
public class HelloWorldController {

    private final HelloWorldService helloWorldService;

    /**
     * Hello World 接口
     *
     * @param name 问候对象名称(可选,默认为World)
     * @param lang 语言代码(可选,默认为zh,支持zh/en)
     * @return 包含问候消息的响应
     */
    @GetMapping("/hello")
    @Operation(
        summary = "Hello World 接口",
        description = "返回问候消息,用于测试系统连通性和健康检查"
    )
    public ApiResponse<HelloWorldData> hello(
            @Parameter(description = "问候对象名称", example = "张三")
            @RequestParam(required = false) String name,
            
            @Parameter(description = "语言代码(zh/en)", example = "zh")
            @RequestParam(required = false) String lang
    ) {
        log.info("收到 Hello World 请求, name={}, lang={}", name, lang);
        
        HelloWorldData data = helloWorldService.generateGreeting(name, lang);
        
        return ApiResponse.success(data);
    }
}
