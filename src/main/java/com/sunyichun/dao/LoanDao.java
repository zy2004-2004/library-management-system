package com.sunyichun.dao;

import com.sunyichun.model.LoanRecord;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 借阅记录数据访问对象。
 */
public class LoanDao {
    private final List<LoanRecord> records = new ArrayList<>();

    public void add(LoanRecord record) {
        records.add(record);
    }

    public Optional<LoanRecord> findByRecordId(String recordId) {
        return records.stream()
                .filter(record -> record.getRecordId().equals(recordId))
                .findFirst();
    }

    public List<LoanRecord> findByMemberId(String memberId) {
        return records.stream()
                .filter(record -> record.getMemberId().equals(memberId))
                .collect(Collectors.toList());
    }

    public List<LoanRecord> findActiveLoans() {
        return records.stream()
                .filter(record -> !record.isReturned())
                .collect(Collectors.toList());
    }

    public List<LoanRecord> findAll() {
        return new ArrayList<>(records);
    }
}
