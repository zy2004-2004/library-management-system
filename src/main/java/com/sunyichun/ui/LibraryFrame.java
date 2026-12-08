package com.sunyichun.ui;

import com.sunyichun.model.Book;
import com.sunyichun.model.LoanRecord;
import com.sunyichun.model.Member;
import com.sunyichun.service.LibraryService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

/**
 * Swing 图形界面。
 * 包含图书管理、读者管理、借阅登记、归还登记和逾期统计等功能。
 */
public class LibraryFrame extends JFrame {
    private final LibraryService service = new LibraryService();

    private JTable bookTable;
    private JTable memberTable;
    private JTable loanTable;
    private DefaultTableModel bookModel;
    private DefaultTableModel memberModel;
    private DefaultTableModel loanModel;
    private JTextField bookKeywordField;
    private JTextField memberKeywordField;
    private JLabel overdueLabel;

    public LibraryFrame() {
        initWindow();
        initTabs();
        loadDemoData();
    }

    private void initWindow() {
        setTitle("图书管理系统 - Java 期末项目");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 680);
        setLocationRelativeTo(null);
    }

    private void initTabs() {
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("图书管理", buildBookPanel());
        tabs.addTab("读者管理", buildMemberPanel());
        tabs.addTab("借阅与归还", buildLoanPanel());
        add(tabs, BorderLayout.CENTER);
    }

    private JPanel buildBookPanel() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bookKeywordField = new JTextField(18);
        JButton searchButton = new JButton("查询");
        JButton addButton = new JButton("新增图书");
        JButton deleteButton = new JButton("删除图书");
        top.add(new JLabel("书名/作者/编号："));
        top.add(bookKeywordField);
        top.add(searchButton);
        top.add(addButton);
        top.add(deleteButton);

        bookModel = new DefaultTableModel(
                new Object[]{"ISBN", "书名", "作者", "出版社", "分类", "库存", "出版日期"}, 0);
        bookTable = new JTable(bookModel);
        panel.add(top, BorderLayout.NORTH);
        panel.add(new JScrollPane(bookTable), BorderLayout.CENTER);

        searchButton.addActionListener(e -> refreshBookTable());
        addButton.addActionListener(e -> showBookDialog(null));
        deleteButton.addActionListener(e -> deleteSelectedBook());
        return panel;
    }

    private JPanel buildMemberPanel() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        memberKeywordField = new JTextField(18);
        JButton searchButton = new JButton("查询");
        JButton addButton = new JButton("新增读者");
        JButton deleteButton = new JButton("删除读者");
        top.add(new JLabel("姓名/编号/电话："));
        top.add(memberKeywordField);
        top.add(searchButton);
        top.add(addButton);
        top.add(deleteButton);

        memberModel = new DefaultTableModel(
                new Object[]{"读者编号", "姓名", "联系电话", "借阅上限"}, 0);
        memberTable = new JTable(memberModel);
        panel.add(top, BorderLayout.NORTH);
        panel.add(new JScrollPane(memberTable), BorderLayout.CENTER);

        searchButton.addActionListener(e -> refreshMemberTable());
        addButton.addActionListener(e -> showMemberDialog(null));
        deleteButton.addActionListener(e -> deleteSelectedMember());
        return panel;
    }

    private JPanel buildLoanPanel() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton borrowButton = new JButton("办理借书");
        JButton returnButton = new JButton("办理还书");
        overdueLabel = new JLabel("当前逾期记录：0 条");
        top.add(borrowButton);
        top.add(returnButton);
        top.add(overdueLabel);

        loanModel = new DefaultTableModel(
                new Object[]{"记录编号", "读者编号", "ISBN", "借出日期", "应还日期", "状态"}, 0);
        loanTable = new JTable(loanModel);
        panel.add(top, BorderLayout.NORTH);
        panel.add(new JScrollPane(loanTable), BorderLayout.CENTER);

        borrowButton.addActionListener(e -> showBorrowDialog());
        returnButton.addActionListener(e -> showReturnDialog());
        return panel;
    }

    private void refreshBookTable() {
        bookModel.setRowCount(0);
        List<Book> books = service.listBooks(bookKeywordField.getText());
        for (Book book : books) {
            bookModel.addRow(new Object[]{
                    book.getIsbn(), book.getTitle(), book.getAuthor(), book.getPublisher(),
                    book.getCategory(), book.getAvailableStock(), book.getPublishDate()
            });
        }
    }

    private void refreshMemberTable() {
        memberModel.setRowCount(0);
        List<Member> members = service.listMembers(memberKeywordField.getText());
        for (Member member : members) {
            memberModel.addRow(new Object[]{
                    member.getMemberId(), member.getName(), member.getPhone(), member.getMaxBorrowLimit()
            });
        }
    }

    private void refreshLoanTable() {
        loanModel.setRowCount(0);
        List<LoanRecord> records = service.listActiveLoans();
        LocalDate today = LocalDate.now();
        for (LoanRecord record : records) {
            String status = record.isOverdue(today) ? "逾期" : "借阅中";
            loanModel.addRow(new Object[]{
                    record.getRecordId(), record.getMemberId(), record.getIsbn(),
                    record.getBorrowDate(), record.getDueDate(), status
            });
        }
        overdueLabel.setText("当前逾期记录：" + service.countOverdueRecords(today) + " 条");
    }

    private void showBookDialog(Book book) {
        JTextField isbnField = new JTextField(book == null ? "" : book.getIsbn());
        JTextField titleField = new JTextField(book == null ? "" : book.getTitle());
        JTextField authorField = new JTextField(book == null ? "" : book.getAuthor());
        JTextField publisherField = new JTextField(book == null ? "" : book.getPublisher());
        JTextField categoryField = new JTextField(book == null ? "" : book.getCategory());
        JTextField stockField = new JTextField(book == null ? String.valueOf(book.getTotalStock()) : "");
        JTextField dateField = new JTextField(book == null ? "" : book.getPublishDate().toString());

        JPanel form = new JPanel(new GridLayout(7, 2, 6, 6));
        form.add(new JLabel("ISBN：")); form.add(isbnField);
        form.add(new JLabel("书名：")); form.add(titleField);
        form.add(new JLabel("作者：")); form.add(authorField);
        form.add(new JLabel("出版社：")); form.add(publisherField);
        form.add(new JLabel("分类：")); form.add(categoryField);
        form.add(new JLabel("库存：")); form.add(stockField);
        form.add(new JLabel("出版日期：")); form.add(dateField);

        int option = JOptionPane.showConfirmDialog(this, form, "图书信息", JOptionPane.OK_CANCEL_OPTION);
        if (option != JOptionPane.OK_OPTION) {
            return;
        }
        try {
            Book newBook = new Book(
                    isbnField.getText().trim(), titleField.getText().trim(), authorField.getText().trim(),
                    publisherField.getText().trim(), categoryField.getText().trim(),
                    Integer.parseInt(stockField.getText().trim()), LocalDate.parse(dateField.getText().trim())
            );
            service.addBook(newBook);
            refreshBookTable();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "输入有误：" + ex.getMessage());
        }
    }

    private void showMemberDialog(Member member) {
        JTextField idField = new JTextField(member == null ? "" : member.getMemberId());
        JTextField nameField = new JTextField(member == null ? "" : member.getName());
        JTextField phoneField = new JTextField(member == null ? "" : member.getPhone());
        JTextField limitField = new JTextField(member == null ? "5" : String.valueOf(member.getMaxBorrowLimit()));

        JPanel form = new JPanel(new GridLayout(4, 2, 6, 6));
        form.add(new JLabel("读者编号：")); form.add(idField);
        form.add(new JLabel("姓名：")); form.add(nameField);
        form.add(new JLabel("联系电话：")); form.add(phoneField);
        form.add(new JLabel("借阅上限：")); form.add(limitField);

        int option = JOptionPane.showConfirmDialog(this, form, "读者信息", JOptionPane.OK_CANCEL_OPTION);
        if (option != JOptionPane.OK_OPTION) {
            return;
        }
        try {
            Member newMember = new Member(
                    idField.getText().trim(), nameField.getText().trim(),
                    phoneField.getText().trim(), Integer.parseInt(limitField.getText().trim())
            );
            service.addMember(newMember);
            refreshMemberTable();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "输入有误：" + ex.getMessage());
        }
    }

    private void showBorrowDialog() {
        JTextField memberField = new JTextField();
        JTextField isbnField = new JTextField();
        JTextField daysField = new JTextField("14");
        JPanel form = new JPanel(new GridLayout(3, 2, 6, 6));
        form.add(new JLabel("读者编号：")); form.add(memberField);
        form.add(new JLabel("ISBN：")); form.add(isbnField);
        form.add(new JLabel("借阅天数：")); form.add(daysField);

        int option = JOptionPane.showConfirmDialog(this, form, "办理借书", JOptionPane.OK_CANCEL_OPTION);
        if (option != JOptionPane.OK_OPTION) {
            return;
        }
        try {
            LoanRecord record = service.borrowBook(
                    memberField.getText().trim(), isbnField.getText().trim(),
                    Integer.parseInt(daysField.getText().trim()), LocalDate.now());
            JOptionPane.showMessageDialog(this, "借书成功：记录编号 " + record.getRecordId());
            refreshLoanTable();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "借书失败：" + ex.getMessage());
        }
    }

    private void showReturnDialog() {
        JTextField recordField = new JTextField();
        JPanel form = new JPanel(new GridLayout(1, 2, 6, 6));
        form.add(new JLabel("借阅记录编号：")); form.add(recordField);
        int option = JOptionPane.showConfirmDialog(this, form, "办理还书", JOptionPane.OK_CANCEL_OPTION);
        if (option != JOptionPane.OK_OPTION) {
            return;
        }
        try {
            service.returnBook(recordField.getText().trim(), LocalDate.now());
            JOptionPane.showMessageDialog(this, "还书成功");
            refreshLoanTable();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "还书失败：" + ex.getMessage());
        }
    }

    private void deleteSelectedBook() {
        int row = bookTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "请先选择要删除的图书");
            return;
        }
        String isbn = String.valueOf(bookModel.getValueAt(row, 0));
        int option = JOptionPane.showConfirmDialog(this, "确认删除图书 " + isbn + "？", "删除确认", JOptionPane.YES_NO_OPTION);
        if (option == JOptionPane.YES_OPTION) {
            service.deleteBook(isbn);
            refreshBookTable();
        }
    }

    private void deleteSelectedMember() {
        int row = memberTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "请先选择要删除的读者");
            return;
        }
        String memberId = String.valueOf(memberModel.getValueAt(row, 0));
        int option = JOptionPane.showConfirmDialog(this, "确认删除读者 " + memberId + "？", "删除确认", JOptionPane.YES_NO_OPTION);
        if (option == JOptionPane.YES_OPTION) {
            service.deleteMember(memberId);
            refreshMemberTable();
        }
    }

    private void loadDemoData() {
        service.addBook(new Book("9787111213826", "Java 核心技术 卷一", "Cay S. Horstmann",
                "机械工业出版社", "编程", 5, LocalDate.of(2019, 1, 1)));
        service.addBook(new Book("9787302324714", "数据结构与算法分析", "Mark Allen Weiss",
                "清华大学出版社", "算法", 3, LocalDate.of(2013, 6, 1)));
        service.addMember(new Member("M001", "SUNYICHUN", "010-00000000", 5));
        service.addMember(new Member("M002", "Kim Minji", "010-11111111", 5));
        refreshBookTable();
        refreshMemberTable();
        refreshLoanTable();
    }
}
