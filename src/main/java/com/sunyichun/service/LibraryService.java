package com.sunyichun.service;

import com.sunyichun.dao.BookDao;
import com.sunyichun.dao.LoanDao;
import com.sunyichun.dao.MemberDao;
import com.sunyichun.model.Book;
import com.sunyichun.model.LoanRecord;
import com.sunyichun.model.Member;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * 业务服务层。
 * 协调 DAO 完成图书、读者和借阅业务规则，避免业务逻辑散落到界面代码中。
 */
public class LibraryService {
    private final BookDao bookDao;
    private final MemberDao memberDao;
    private final LoanDao loanDao;
    private int recordSequence = 1;

    public LibraryService() {
        this.bookDao = new BookDao();
        this.memberDao = new MemberDao();
        this.loanDao = new LoanDao();
    }

    public LibraryService(BookDao bookDao, MemberDao memberDao, LoanDao loanDao) {
        this.bookDao = bookDao;
        this.memberDao = memberDao;
        this.loanDao = loanDao;
    }

    public void addBook(Book book) {
        bookDao.add(book);
    }

    public List<Book> listBooks(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return bookDao.findAll();
        }
        return bookDao.searchByKeyword(keyword.trim());
    }

    public Optional<Book> getBook(String isbn) {
        return bookDao.findByIsbn(isbn);
    }

    public boolean deleteBook(String isbn) {
        return bookDao.delete(isbn);
    }

    public void addMember(Member member) {
        memberDao.add(member);
    }

    public List<Member> listMembers(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return memberDao.findAll();
        }
        return memberDao.searchByKeyword(keyword.trim());
    }

    public boolean deleteMember(String memberId) {
        return memberDao.delete(memberId);
    }

    /**
     * 办理借书。
     * 校验读者存在、图书存在、库存充足、未超借阅上限，并写入借阅记录。
     *
     * @return 成功时返回借阅记录；失败时抛出带说明信息的异常。
     */
    public LoanRecord borrowBook(String memberId, String isbn, int borrowDays, LocalDate today) {
        Member member = memberDao.findByMemberId(memberId)
                .orElseThrow(() -> new IllegalArgumentException("读者编号不存在：" + memberId));
        Book book = bookDao.findByIsbn(isbn)
                .orElseThrow(() -> new IllegalArgumentException("图书编号不存在：" + isbn));

        long activeCount = loanDao.findByMemberId(memberId).stream()
                .filter(record -> !record.isReturned())
                .count();
        if (activeCount >= member.getMaxBorrowLimit()) {
            throw new IllegalStateException("读者已达到借阅上限：" + member.getMaxBorrowLimit());
        }
        if (!book.borrowOne()) {
            throw new IllegalStateException("图书库存不足，无法借出：" + book.getTitle());
        }

        String recordId = "LR" + String.format("%04d", recordSequence++);
        LoanRecord record = new LoanRecord(recordId, memberId, isbn, today, today.plusDays(borrowDays));
        loanDao.add(record);
        return record;
    }

    /**
     * 办理还书。
     */
    public LoanRecord returnBook(String recordId, LocalDate returnDate) {
        LoanRecord record = loanDao.findByRecordId(recordId)
                .orElseThrow(() -> new IllegalArgumentException("借阅记录不存在：" + recordId));
        if (record.isReturned()) {
            throw new IllegalStateException("该图书已归还：" + recordId);
        }
        Book book = bookDao.findByIsbn(record.getIsbn())
                .orElseThrow(() -> new IllegalStateException("对应图书记录缺失：" + record.getIsbn()));
        book.returnOne();
        record.markReturned(returnDate);
        return record;
    }

    public List<LoanRecord> listActiveLoans() {
        return loanDao.findActiveLoans();
    }

    public List<LoanRecord> listAllRecords() {
        return loanDao.findAll();
    }

    public long countOverdueRecords(LocalDate today) {
        return loanDao.findActiveLoans().stream()
                .filter(record -> record.isOverdue(today))
                .count();
    }
}
