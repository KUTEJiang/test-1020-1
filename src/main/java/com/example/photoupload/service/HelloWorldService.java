package com.example.photoupload.service;

import com.example.photoupload.dto.HelloWorldData;

/**
 * Hello World 服务接口
 */
public interface HelloWorldService {
    
    /**
     * 生成个性化问候消息
     *
     * @param name 问候对象名称
     * @param lang 语言代码
     * @return 问候数据
     */
    HelloWorldData generateGreeting(String name, String lang);
}
