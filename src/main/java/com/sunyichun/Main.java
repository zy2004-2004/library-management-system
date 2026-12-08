package com.sunyichun;

import com.sunyichun.ui.LibraryFrame;

import javax.swing.SwingUtilities;

/**
 * 程序入口。
 * 运行本类即可启动图书管理系统图形界面。
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LibraryFrame frame = new LibraryFrame();
            frame.setVisible(true);
        });
    }
}
