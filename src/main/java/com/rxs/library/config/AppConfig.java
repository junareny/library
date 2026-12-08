package com.rxs.library.config;

import java.time.Clock;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 描述 : 通用应用配置，统一提供 UTC 时钟以支持可重复的时间边界测试。
 *
 * @author : renyajun
 * @version : v1
 */
@Configuration
public class AppConfig {
    @Bean
    Clock clock() {
        return Clock.systemUTC();
    }
}
