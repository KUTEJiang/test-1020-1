package com.example.photoupload.controller;

import com.example.photoupload.common.ApiResponse;
import com.example.photoupload.dto.HelloWorldData;
import com.example.photoupload.service.HelloWorldService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * HelloWorldController 单元测试
 */
@WebMvcTest(HelloWorldController.class)
@DisplayName("HelloWorldController 单元测试")
class HelloWorldControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private HelloWorldService helloWorldService;

    @Test
    @DisplayName("TC-C-001: 无参数请求")
    void testHello_NoParameters() throws Exception {
        // Given
        HelloWorldData mockData = new HelloWorldData(
            "你好,World!",
            "1.0.0",
            "2024-01-01 12:00:00"
        );
        when(helloWorldService.generateGreeting(any(), any())).thenReturn(mockData);

        // When & Then
        mockMvc.perform(get("/api/hello"))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(content().contentType("application/json"))
            .andExpect(jsonPath("$.success").value(true))
            .andExpect(jsonPath("$.message").value("操作成功"))
            .andExpect(jsonPath("$.data.greeting").value("你好,World!"))
            .andExpect(jsonPath("$.data.version").value("1.0.0"))
            .andExpect(jsonPath("$.data.serverTime").value("2024-01-01 12:00:00"))
            .andExpect(jsonPath("$.timestamp").isNumber());

        verify(helloWorldService).generateGreeting(any(), any());
    }

    @Test
    @DisplayName("TC-C-002: 带 name 参数")
    void testHello_WithName() throws Exception {
        // Given
        String name = "张三";
        HelloWorldData mockData = new HelloWorldData(
            "你好,张三!",
            "1.0.0",
            "2024-01-01 12:00:00"
        );
        when(helloWorldService.generateGreeting(eq(name), any())).thenReturn(mockData);

        // When & Then
        mockMvc.perform(get("/api/hello")
                .param("name", name))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.success").value(true))
            .andExpect(jsonPath("$.data.greeting").value("你好,张三!"));

        verify(helloWorldService).generateGreeting(eq(name), any());
    }

    @Test
    @DisplayName("TC-C-003: 带 lang 参数")
    void testHello_WithLang() throws Exception {
        // Given
        String lang = "en";
        HelloWorldData mockData = new HelloWorldData(
            "Hello, World!",
            "1.0.0",
            "2024-01-01 12:00:00"
        );
        when(helloWorldService.generateGreeting(any(), eq(lang))).thenReturn(mockData);

        // When & Then
        mockMvc.perform(get("/api/hello")
                .param("lang", lang))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.success").value(true))
            .andExpect(jsonPath("$.data.greeting").value("Hello, World!"));

        verify(helloWorldService).generateGreeting(any(), eq(lang));
    }

    @Test
    @DisplayName("TC-C-002 & TC-C-003: 带 name 和 lang 参数")
    void testHello_WithNameAndLang() throws Exception {
        // Given
        String name = "张三";
        String lang = "zh";
        HelloWorldData mockData = new HelloWorldData(
            "你好,张三!",
            "1.0.0",
            "2024-01-01 12:00:00"
        );
        when(helloWorldService.generateGreeting(eq(name), eq(lang))).thenReturn(mockData);

        // When & Then
        mockMvc.perform(get("/api/hello")
                .param("name", name)
                .param("lang", lang))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.success").value(true))
            .andExpect(jsonPath("$.data.greeting").value("你好,张三!"))
            .andExpect(jsonPath("$.data.version").value("1.0.0"))
            .andExpect(jsonPath("$.data.serverTime").value("2024-01-01 12:00:00"));

        verify(helloWorldService).generateGreeting(eq(name), eq(lang));
    }

    @Test
    @DisplayName("TC-C-004: name 超长返回400错误")
    void testHello_NameTooLong() throws Exception {
        // Given
        String longName = "a".repeat(51);
        when(helloWorldService.generateGreeting(eq(longName), any()))
            .thenThrow(new IllegalArgumentException("参数 name 长度不能超过50个字符"));

        // When & Then
        mockMvc.perform(get("/api/hello")
                .param("name", longName))
            .andDo(print())
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.success").value(false))
            .andExpect(jsonPath("$.message").value("参数 name 长度不能超过50个字符"))
            .andExpect(jsonPath("$.data").isEmpty());
    }

    @Test
    @DisplayName("TC-C-005: 不支持的语言使用默认语言")
    void testHello_UnsupportedLanguage() throws Exception {
        // Given
        String lang = "fr";
        HelloWorldData mockData = new HelloWorldData(
            "你好,World!",
            "1.0.0",
            "2024-01-01 12:00:00"
        );
        when(helloWorldService.generateGreeting(any(), eq(lang))).thenReturn(mockData);

        // When & Then
        mockMvc.perform(get("/api/hello")
                .param("lang", lang))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.success").value(true))
            .andExpect(jsonPath("$.data.greeting").value("你好,World!"));
    }

    @Test
    @DisplayName("响应格式验证 - 所有必需字段都存在")
    void testHello_ResponseFormat() throws Exception {
        // Given
        HelloWorldData mockData = new HelloWorldData(
            "你好,World!",
            "1.0.0",
            "2024-01-01 12:00:00"
        );
        when(helloWorldService.generateGreeting(any(), any())).thenReturn(mockData);

        // When & Then
        mockMvc.perform(get("/api/hello"))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.success").exists())
            .andExpect(jsonPath("$.message").exists())
            .andExpect(jsonPath("$.data").exists())
            .andExpect(jsonPath("$.timestamp").exists())
            .andExpect(jsonPath("$.data.greeting").exists())
            .andExpect(jsonPath("$.data.version").exists())
            .andExpect(jsonPath("$.data.serverTime").exists());
    }

    @Test
    @DisplayName("英文问候验证")
    void testHello_EnglishGreeting() throws Exception {
        // Given
        String name = "John";
        String lang = "en";
        HelloWorldData mockData = new HelloWorldData(
            "Hello, John!",
            "1.0.0",
            "2024-01-01 12:00:00"
        );
        when(helloWorldService.generateGreeting(eq(name), eq(lang))).thenReturn(mockData);

        // When & Then
        mockMvc.perform(get("/api/hello")
                .param("name", name)
                .param("lang", lang))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.data.greeting").value("Hello, John!"));
    }
}
