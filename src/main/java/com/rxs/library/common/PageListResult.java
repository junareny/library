package com.rxs.library.common;

import java.util.List;

/**
 * 描述 : 参考 SIF 的分页结果，total 为总数，data 为当前页。
 *
 * @author : renyajun
 * @version : v1
 */
public record PageListResult<T>(
        /** 返回码。 */ String code,
        /** 返回消息。 */ String msg,
        /** 分页数据。 */ PageBody<T> body) {
    /**
     * 描述 : 分页数据。
     *
     * @author : renyajun
     * @version : v1
     */
    public record PageBody<T>(
            /** 总记录数。 */ long total,
            /** 当前页数据。 */ List<T> data) {}
}
