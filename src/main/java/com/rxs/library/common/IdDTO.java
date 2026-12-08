package com.rxs.library.common;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import com.rxs.library.exception.LibraryErrorCode;

/**
 * 描述 : 单记录请求参数。
 *
 * @author : renyajun
 * @version : v1
 */
public record IdDTO(
        /** 记录 ID。 */
        @NotNull(message = "{" + LibraryErrorCode.Keys.ID_REQUIRED + "}")
                @Positive(message = "{" + LibraryErrorCode.Keys.ID_POSITIVE + "}")
                Long id) {}
