package com.rxs.library.loan.domain.vo;

import java.time.Instant;

import com.rxs.library.loan.domain.entity.LoanTPO;

/**
 * 描述 : 借阅响应，状态根据当前时刻和归还时间动态推导。
 *
 * @author : renyajun
 * @version : v1
 */
public record LoanVO(
        /** 借阅 ID。 */ Long id,
        /** 图书 ID。 */ Long bookId,
        /** 借阅时间。 */ Instant borrowedAt,
        /** 应还时间。 */ Instant dueAt,
        /** 归还时间。 */ Instant returnedAt,
        /** 借阅状态。 */ String status) {
    public static LoanVO from(LoanTPO loan, Instant now) {
        String status =
                loan.getReturnedAt() != null
                        ? "RETURNED"
                        : now.isAfter(loan.getDueAt()) ? "OVERDUE" : "BORROWED";
        return new LoanVO(
                loan.getId(),
                loan.getBookId(),
                loan.getBorrowedAt(),
                loan.getDueAt(),
                loan.getReturnedAt(),
                status);
    }
}
