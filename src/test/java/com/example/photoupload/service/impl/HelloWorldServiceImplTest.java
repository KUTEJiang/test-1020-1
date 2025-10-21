package com.example.photoupload.service.impl;

import com.example.photoupload.config.AppProperties;
import com.example.photoupload.config.HelloWorldProperties;
import com.example.photoupload.dto.HelloWorldData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

/**
 * HelloWorldService 单元测试
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("HelloWorldService 单元测试")
class HelloWorldServiceImplTest {

    @Mock
    private HelloWorldProperties helloWorldProperties;

    @Mock
    private AppProperties appProperties;

    @InjectMocks
    private HelloWorldServiceImpl helloWorldService;

    @BeforeEach
    void setUp() {
        // 设置默认配置
        when(helloWorldProperties.getDefaultName()).thenReturn("World");
        when(helloWorldProperties.getSupportedLanguages()).thenReturn(List.of("zh", "en"));
        when(appProperties.getVersion()).thenReturn("1.0.0");
    }

    @Test
    @DisplayName("TC-S-001: 中文问候生成")
    void testGenerateGreeting_Chinese() {
        // Given
        String name = "张三";
        String lang = "zh";

        // When
        HelloWorldData result = helloWorldService.generateGreeting(name, lang);

        // Then
        assertNotNull(result);
        assertEquals("你好,张三!", result.getGreeting());
        assertEquals("1.0.0", result.getVersion());
        assertNotNull(result.getServerTime());
        assertTrue(result.getServerTime().matches("\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}"));
    }

    @Test
    @DisplayName("TC-S-002: 英文问候生成")
    void testGenerateGreeting_English() {
        // Given
        String name = "John";
        String lang = "en";

        // When
        HelloWorldData result = helloWorldService.generateGreeting(name, lang);

        // Then
        assertNotNull(result);
        assertEquals("Hello, John!", result.getGreeting());
        assertEquals("1.0.0", result.getVersion());
        assertNotNull(result.getServerTime());
    }

    @Test
    @DisplayName("TC-S-003: 默认值处理 - name为null")
    void testGenerateGreeting_NullName() {
        // Given
        String name = null;
        String lang = "zh";

        // When
        HelloWorldData result = helloWorldService.generateGreeting(name, lang);

        // Then
        assertNotNull(result);
        assertEquals("你好,World!", result.getGreeting());
    }

    @Test
    @DisplayName("TC-S-003: 默认值处理 - name为空字符串")
    void testGenerateGreeting_EmptyName() {
        // Given
        String name = "";
        String lang = "zh";

        // When
        HelloWorldData result = helloWorldService.generateGreeting(name, lang);

        // Then
        assertNotNull(result);
        assertEquals("你好,World!", result.getGreeting());
    }

    @Test
    @DisplayName("TC-S-003: 默认值处理 - lang为null")
    void testGenerateGreeting_NullLang() {
        // Given
        String name = "张三";
        String lang = null;

        // When
        HelloWorldData result = helloWorldService.generateGreeting(name, lang);

        // Then
        assertNotNull(result);
        assertEquals("你好,张三!", result.getGreeting());
    }

    @Test
    @DisplayName("TC-S-003: 默认值处理 - 所有参数为null")
    void testGenerateGreeting_AllNull() {
        // When
        HelloWorldData result = helloWorldService.generateGreeting(null, null);

        // Then
        assertNotNull(result);
        assertEquals("你好,World!", result.getGreeting());
    }

    @Test
    @DisplayName("不支持的语言回退到默认语言")
    void testGenerateGreeting_UnsupportedLanguage() {
        // Given
        String name = "Test";
        String lang = "fr";

        // When
        HelloWorldData result = helloWorldService.generateGreeting(name, lang);

        // Then
        assertNotNull(result);
        assertEquals("你好,Test!", result.getGreeting());
    }

    @Test
    @DisplayName("名称超长抛出异常")
    void testGenerateGreeting_NameTooLong() {
        // Given
        String name = "a".repeat(51); // 51个字符
        String lang = "zh";

        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> helloWorldService.generateGreeting(name, lang)
        );
        
        assertEquals("参数 name 长度不能超过50个字符", exception.getMessage());
    }

    @Test
    @DisplayName("名称刚好50个字符")
    void testGenerateGreeting_NameExactly50Chars() {
        // Given
        String name = "a".repeat(50);
        String lang = "zh";

        // When
        HelloWorldData result = helloWorldService.generateGreeting(name, lang);

        // Then
        assertNotNull(result);
        assertTrue(result.getGreeting().contains(name));
    }

    @Test
    @DisplayName("TC-S-004: 系统信息获取 - 版本号格式正确")
    void testGenerateGreeting_VersionFormat() {
        // When
        HelloWorldData result = helloWorldService.generateGreeting("Test", "zh");

        // Then
        assertNotNull(result.getVersion());
        assertTrue(result.getVersion().matches("\\d+\\.\\d+\\.\\d+"));
    }

    @Test
    @DisplayName("TC-S-004: 系统信息获取 - 时间格式正确")
    void testGenerateGreeting_TimeFormat() {
        // When
        HelloWorldData result = helloWorldService.generateGreeting("Test", "zh");

        // Then
        assertNotNull(result.getServerTime());
        assertTrue(result.getServerTime().matches("\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}"));
    }

    @Test
    @DisplayName("大小写不敏感的语言代码")
    void testGenerateGreeting_CaseInsensitiveLang() {
        // Given
        String name = "Test";

        // When
        HelloWorldData resultEN = helloWorldService.generateGreeting(name, "EN");
        HelloWorldData resultZh = helloWorldService.generateGreeting(name, "ZH");

        // Then
        assertEquals("Hello, Test!", resultEN.getGreeting());
        assertEquals("你好,Test!", resultZh.getGreeting());
    }

    @Test
    @DisplayName("名称前后有空格会被trim")
    void testGenerateGreeting_NameWithSpaces() {
        // Given
        String name = "  张三  ";
        String lang = "zh";

        // When
        HelloWorldData result = helloWorldService.generateGreeting(name, lang);

        // Then
        assertNotNull(result);
        assertEquals("你好,张三!", result.getGreeting());
    }
}
