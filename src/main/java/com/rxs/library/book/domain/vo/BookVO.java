package com.rxs.library.book.domain.vo;

import com.rxs.library.book.domain.entity.BookTPO;

/**
 * 描述 : 公开书目响应，包含馆藏数量和当前可借数量。
 *
 * @author : renyajun
 * @version : v1
 */
public record BookVO(
        /** 图书 ID。 */ Long id,
        /** 书名。 */ String title,
        /** 作者。 */ String author,
        /** ISBN。 */ String isbn,
        /** 馆藏总数。 */ int totalCopies,
        /** 当前可借数量。 */ int availableCopies) {
    public static BookVO from(BookTPO b) {
        return new BookVO(
                b.getId(),
                b.getTitle(),
                b.getAuthor(),
                b.getIsbn(),
                b.getTotalCopies(),
                b.getAvailableCopies());
    }
}
