package com.rxs.library.loan.domain.entity;

import java.time.Instant;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 描述 : 保留历史记录的借阅模型，未归还记录占用库存和额度。
 *
 * @author : renyajun
 * @version : v1
 */
@Data
@Accessors(chain = true)
@TableName("loans")
public class LoanTPO {
    /** 借阅 ID。 */
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 用户 ID。 */
    private Long userId;

    /** 图书 ID。 */
    private Long bookId;

    /** 借阅时间。 */
    private Instant borrowedAt;

    /** 应还时间。 */
    private Instant dueAt;

    /** 归还时间。 */
    private Instant returnedAt;

    public LoanTPO() {}

    public LoanTPO(Long userId, Long bookId, Instant borrowedAt, Instant dueAt) {
        this.userId = userId;
        this.bookId = bookId;
        this.borrowedAt = borrowedAt;
        this.dueAt = dueAt;
    }
}
