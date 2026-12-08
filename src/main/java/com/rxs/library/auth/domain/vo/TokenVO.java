package com.rxs.library.auth.domain.vo;

/**
 * 描述 : 访问令牌及有效秒数。
 *
 * @author : renyajun
 * @version : v1
 */
public record TokenVO(
        /** 访问令牌。 */
        String accessToken,
        /** 令牌类型。 */
        String tokenType,
        /** 有效秒数。 */
        long expiresIn) {}
