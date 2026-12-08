package com.rxs.library.security.ratelimit;

import java.time.Duration;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import org.hibernate.validator.constraints.time.DurationMax;
import org.hibernate.validator.constraints.time.DurationMin;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import lombok.Data;

/**
 * 描述 : 单实例令牌桶配置，容量表示允许的初始突发量及每周期补充量。
 *
 * @author : renyajun
 * @version : v1
 */
@Data
@Validated
@ConfigurationProperties("app.rate-limit")
public class RateLimitProperties {
    /** 是否启用限流。 */
    private boolean enabled = true;

    /** 最大令牌桶数量。 */
    @Min(1)
    @Max(1000000)
    private int maxBuckets = 10000;

    /** 登录限流规则。 */
    @Valid @NotNull private Rule login = new Rule(20, Duration.ofMinutes(1));
    /** 注册限流规则。 */
    @Valid @NotNull private Rule register = new Rule(5, Duration.ofMinutes(1));
    /** 借还限流规则。 */
    @Valid @NotNull private Rule loan = new Rule(10, Duration.ofMinutes(1));
    /** 借还限流规则。 */
    @Valid @NotNull private Rule queryBook = new Rule(240, Duration.ofMinutes(1));

    /**
     * 描述 : 使用连续补充策略，空闲一个完整周期后可安全回收令牌桶。
     *
     * @author : renyajun
     * @version : v1
     */
    public record Rule(
            /** 桶容量。 */
            @Min(1) @Max(1000000) long capacity,
            /** 令牌补充周期。 */
            @NotNull @DurationMin(millis = 1) @DurationMax(days = 1) Duration period) {}
}
