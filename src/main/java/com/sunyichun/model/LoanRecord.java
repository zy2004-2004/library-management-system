package com.sunyichun.model;

import java.time.LocalDate;

/**
 * 借阅记录实体类。
 * 记录读者、图书、借出日期、应还日期与归还状态。
 */
public class LoanRecord {
    private String recordId;
    private String memberId;
    private String isbn;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private boolean returned;
    private LocalDate returnDate;

    public LoanRecord(String recordId, String memberId, String isbn,
                      LocalDate borrowDate, LocalDate dueDate) {
        this.recordId = recordId;
        this.memberId = memberId;
        this.isbn = isbn;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.returned = false;
    }

    public String getRecordId() { return recordId; }
    public String getMemberId() { return memberId; }
    public String getIsbn() { return isbn; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public LocalDate getDueDate() { return dueDate; }
    public boolean isReturned() { return returned; }
    public LocalDate getReturnDate() { return returnDate; }

    public void markReturned(LocalDate returnDate) {
        this.returned = true;
        this.returnDate = returnDate;
    }

    public boolean isOverdue(LocalDate today) {
        return !returned && today.isAfter(dueDate);
    }

    @Override
    public String toString() {
        return String.format("%s | 读者 %s | 图书 %s | 借出 %s | 应还 %s | 已归还 %s",
                recordId, memberId, isbn, borrowDate, dueDate, returned);
    }
}
