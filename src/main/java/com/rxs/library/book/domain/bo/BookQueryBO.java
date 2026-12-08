package com.rxs.library.book.domain.bo;

import jakarta.validation.constraints.Size;

import com.rxs.library.exception.LibraryErrorCode;

/**
 * 描述 : 按书名进行字面包含查询。
 *
 * @author : renyajun
 * @version : v1
 */
public record BookQueryBO(
        /** 书名查询条件。 */
        @Size(max = 255, message = "{" + LibraryErrorCode.Keys.TITLE_LENGTH + "}") String title) {}
