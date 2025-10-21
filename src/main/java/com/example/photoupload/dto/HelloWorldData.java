package com.example.photoupload.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Hello World 响应数据
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Hello World响应数据")
public class HelloWorldData {
    
    /**
     * 问候语内容
     */
    @Schema(description = "问候语内容", example = "你好,World!")
    private String greeting;
    
    /**
     * 系统版本号
     */
    @Schema(description = "系统版本号", example = "1.0.0")
    private String version;
    
    /**
     * 服务器当前时间
     */
    @Schema(description = "服务器当前时间", example = "2024-01-01 12:00:00")
    private String serverTime;
}
