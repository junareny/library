package com.rxs.library.common;

/**
 * 描述 : 参考 SIF 的统一结果协议，body 为业务数据。
 *
 * @author : renyajun
 * @version : v1
 */
public record Result<T>(
        /** 返回码。 */ String code,
        /** 返回消息。 */ String msg,
        /** 业务数据。 */ T body) {
    public static Result<Void> failure(MessageCode code, String msg) {
        return new Result<>(code.getCode(), msg, null);
    }
}
