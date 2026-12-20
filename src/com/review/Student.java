package com.review;

import java.text.DecimalFormat;

public class Student {
    private String id;
    private String name;
    private int chinese;
    private int math;
    private int english;

    // 格式化工具，用于保留两位小数
    private static final DecimalFormat DF = new DecimalFormat("#.00");

    // 构造方法、getter/setter、计算总分、平均分的方法

    public Student(String id, String name, int chinese, int math, int english) {
        this.id = id;
        this.name = name;
        this.chinese = chinese;
        this.math = math;
        this.english = english;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getChinese() {
        return chinese;
    }

    public void setChinese(int chinese) {
        this.chinese = chinese;
    }

    public int getMath() {
        return math;
    }

    public void setMath(int math) {
        this.math = math;
    }

    public int getEnglish() {
        return english;
    }

    public void setEnglish(int english) {
        this.english = english;
    }

    /**
     * 计算总分
     */
    public int getTotalScore() {
        return chinese + math + english;
    }

    /**
     * 计算平均分（保留两位小数）
     */
    public double getAverageScore() {
        return getTotalScore() / 3.0;
    }

    /**
     * 格式化平均分（保留两位小数）
     */
    public String getFormattedAverage() {
        return DF.format(getAverageScore());
    }

    @Override
    public String toString() {
        return String.format("学号:%s, 姓名:%s, 语文:%d, 数学:%d, 英语:%d, 总分:%d, 平均分:%s",
                id, name, chinese, math, english, getTotalScore(), getFormattedAverage());
    }

}