package com.sunyichun.service;

import com.sunyichun.dao.BookDao;
import com.sunyichun.dao.LoanDao;
import com.sunyichun.dao.MemberDao;
import com.sunyichun.model.Book;
import com.sunyichun.model.LoanRecord;
import com.sunyichun.model.Member;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalDate;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * 图书管理系统业务规则测试。
 */
public class LibraryServiceTest {
    private LibraryService service;
    private LocalDate today;

    @Before
    public void setUp() {
        service = new LibraryService(new BookDao(), new MemberDao(), new LoanDao());
        today = LocalDate.of(2026, 12, 8);
        service.addBook(new Book("B001", "Java 教材", "作者", "出版社", "编程", 2, today));
        service.addMember(new Member("M001", "读者", "010-00000000", 1));
    }

    @Test
    public void borrowBookShouldReduceStock() {
        LoanRecord record = service.borrowBook("M001", "B001", 14, today);
        assertEquals(1, service.getBook("B001").orElseThrow().getAvailableStock());
        assertFalse(record.isReturned());
    }

    @Test(expected = IllegalStateException.class)
    public void borrowShouldFailWhenLimitReached() {
        service.borrowBook("M001", "B001", 14, today);
        service.addBook(new Book("B002", "算法教材", "作者", "出版社", "算法", 1, today));
        service.borrowBook("M001", "B002", 14, today);
    }

    @Test
    public void returnBookShouldRestoreStock() {
        service.borrowBook("M001", "B001", 14, today);
        LoanRecord record = service.listActiveLoans().get(0);
        service.returnBook(record.getRecordId(), today.plusDays(5));
        assertEquals(2, service.getBook("B001").orElseThrow().getAvailableStock());
        assertTrue(record.isReturned());
    }

    @Test
    public void overdueRecordShouldBeDetected() {
        LoanRecord record = service.borrowBook("M001", "B001", 14, today);
        assertTrue(record.isOverdue(today.plusDays(15)));
        assertFalse(record.isOverdue(today.plusDays(10)));
    }
}
