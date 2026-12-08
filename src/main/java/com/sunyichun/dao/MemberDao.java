package com.sunyichun.dao;

import com.sunyichun.model.Member;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 读者数据访问对象。
 */
public class MemberDao {
    private final List<Member> members = new ArrayList<>();

    public void add(Member member) {
        members.add(member);
    }

    public boolean update(Member member) {
        Optional<Member> existing = findByMemberId(member.getMemberId());
        if (!existing.isPresent()) {
            return false;
        }
        Member target = existing.get();
        target.setName(member.getName());
        target.setPhone(member.getPhone());
        target.setMaxBorrowLimit(member.getMaxBorrowLimit());
        return true;
    }

    public boolean delete(String memberId) {
        return members.removeIf(member -> member.getMemberId().equals(memberId));
    }

    public Optional<Member> findByMemberId(String memberId) {
        return members.stream()
                .filter(member -> member.getMemberId().equals(memberId))
                .findFirst();
    }

    public List<Member> searchByKeyword(String keyword) {
        String lowerKeyword = keyword.toLowerCase();
        return members.stream()
                .filter(member -> member.getName().toLowerCase().contains(lowerKeyword)
                        || member.getMemberId().toLowerCase().contains(lowerKeyword)
                        || member.getPhone().contains(keyword))
                .collect(Collectors.toList());
    }

    public List<Member> findAll() {
        return new ArrayList<>(members);
    }
}
