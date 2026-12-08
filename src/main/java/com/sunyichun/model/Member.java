package com.sunyichun.model;

/**
 * 读者实体类。
 * 包含读者编号、姓名、联系方式与可借图书数量上限。
 */
public class Member {
    private String memberId;
    private String name;
    private String phone;
    private int maxBorrowLimit;

    public Member(String memberId, String name, String phone, int maxBorrowLimit) {
        this.memberId = memberId;
        this.name = name;
        this.phone = phone;
        this.maxBorrowLimit = maxBorrowLimit;
    }

    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public int getMaxBorrowLimit() { return maxBorrowLimit; }

    public void setName(String name) { this.name = name; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setMaxBorrowLimit(int maxBorrowLimit) { this.maxBorrowLimit = maxBorrowLimit; }

    @Override
    public String toString() {
        return String.format("%s | %s | %s | 借阅上限 %d",
                memberId, name, phone, maxBorrowLimit);
    }
}
