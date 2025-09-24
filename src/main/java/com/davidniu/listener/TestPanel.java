package com.davidniu.listener;

import java.awt.Color;

import java.awt.Frame;
import java.awt.Panel;
import java.awt.event.WindowEvent;
import java.awt.event.WindowAdapter;

public class TestPanel {
    public static void main(String[] args) {
        Frame frame = new Frame("中秋节快乐！");
        Panel panel = new Panel(null);
        frame.setLayout(null);
        frame.setBounds(300,300,500,500);
        frame.setBackground(new Color(194, 222, 236));
        panel.setBackground(new Color(14, 137, 228));
        panel.setBounds(50,50,400,400);
        frame.add(panel);
        frame.setVisible(true);
        /*frame.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {
                System.out.println("打开窗口");
            }

            @Override
            public void windowClosing(WindowEvent e) {
                System.out.println("关闭窗口中...");
                System.exit(0);
            }

            @Override
            public void windowClosed(WindowEvent e) {
                System.out.println("窗口已关闭");
            }

            @Override
            public void windowIconified(WindowEvent e) {
                System.out.println("窗口最小化");
            }

            @Override
            public void windowDeiconified(WindowEvent e) {
                System.out.println("窗口恢复");
            }

            @Override
            public void windowActivated(WindowEvent e) {
                System.out.println("窗口获得焦点");
            }

            @Override
            public void windowDeactivated(WindowEvent e) {
                System.out.println("窗口失去焦点");
            }
        }); */
        frame.addWindowListener(new WindowAdapter(){
            @Override
            public void windowClosing(WindowEvent e) {
                super.windowClosing(e);
                System.exit(0);
            }
        });
        System.out.println("程序结束");
    }
}
