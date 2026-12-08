package com.rxs.library.common;

/**
 * 描述 : 统一消息协议，message 为国际化资源键，不保存固定语言文案。
 *
 * @author : renyajun
 * @version : v1
 */
public interface MessageCode {
    String getCode();

    String getMessage();
}
