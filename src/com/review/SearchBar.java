package com.review;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SearchBar extends JFrame {

    SearchBar searchBar;


    public SearchBar() {
        searchBar=this;
        // 设置窗口标题
        setTitle("学生信息搜索");
        // 设置窗口大小
        setSize(400, 300);
        // 设置窗口关闭操作
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // 居中显示
        setLocationRelativeTo(null);

        // 创建主面板 采用网格袋布局
        JPanel mainPanel = new JPanel(new GridBagLayout());
        // 创建 GridBagConstraints 对象，用于指定每个组件在 GridBagLayout 中的布局约束
        GridBagConstraints gbc = new GridBagConstraints();
        //设置组件周围的边距（insets）
        //参数顺序：上、左、下、右（单位：像素）
        //这里设置为各边都有5像素的间距，使组件之间不会紧贴在一起
        gbc.insets = new Insets(5, 5, 5, 5);
        //设置当组件小于其显示区域时如何填充空
        //HORIZONTAL 表示水平方向填充
        //其他可选值：
        //VERTICAL：垂直方向填充
        //BOTH：水平和垂直都填充
        //NONE：不填充（默认）
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // 标题标签
        JLabel titleLabel = new JLabel("用户注册", JLabel.CENTER);
        titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 18));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        mainPanel.add(titleLabel, gbc);

        // 用户名标签和文本框
//        JLabel usernameLabel = new JLabel("用户名：");
//        gbc.gridx = 0;
//        gbc.gridy = 1;
//        gbc.gridwidth = 1;
//        mainPanel.add(usernameLabel, gbc);

        JTextField searchBar = new JTextField(20);
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        mainPanel.add(searchBar, gbc);

        // 搜索按钮
        JButton searchBarBtn = new JButton("搜索");
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        mainPanel.add(searchBarBtn, gbc);

        JButton resetBar = new JButton("重置");
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;

        mainPanel.add(resetBar, gbc);

        // 添加主面板到窗口
        add(mainPanel);

        // 注册按钮事件处理
        searchBarBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String searchBarText = searchBar.getText();
                System.out.println(searchBarText);
            }
        });
    }

    public static void main(String[] args) {
        new SearchBar().setVisible(true);
    }
}