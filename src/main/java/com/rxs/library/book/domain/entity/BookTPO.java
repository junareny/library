package com.rxs.library.book.domain.entity;

import java.time.Instant;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 描述 : 书目及多副本库存模型。
 *
 * @author : renyajun
 * @version : v1
 */
@Data
@Accessors(chain = true)
@TableName("books")
public class BookTPO {
    /** 图书 ID。 */
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 书名。 */
    private String title;

    /** 作者。 */
    private String author;

    /** ISBN。 */
    private String isbn;

    /** 馆藏总数。 */
    private int totalCopies;

    /** 当前可借数量。 */
    private int availableCopies;

    /** 创建时间。 */
    private Instant createdAt;

    public BookTPO() {}
}
