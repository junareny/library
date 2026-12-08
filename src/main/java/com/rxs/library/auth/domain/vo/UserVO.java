package com.rxs.library.auth.domain.vo;

/**
 * 描述 : 注册用户公开身份。
 *
 * @author : renyajun
 * @version : v1
 */
public record UserVO(
        /** 用户 ID。 */ Long id,
        /** 用户名。 */ String username) {}
