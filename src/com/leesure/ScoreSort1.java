package com.leesure;

import java.io.*;
import java.util.*;

class Student1 {
    private String id;
    private String name;
    private int totalScore;

    public Student1(String id, String name, int totalScore) {
        this.id = id;
        this.name = name;
        this.totalScore = totalScore;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getTotalScore() { return totalScore; }
}

public class ScoreSort1 {
    public static void main(String[] args) {
        String inputFile = "score.txt";
        String outputFile = "report.txt";
        List<Student> students = new ArrayList<>();

        BufferedReader br = null;
        try  {
            br=new BufferedReader(new FileReader(inputFile));
            String line;
            boolean isFirstLine = true;
            while ((line = br.readLine()) != null) {
                // 跳过表头（第一行）
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }
                // 按逗号分割，去除可能的首尾空格
                String[] parts = line.split(",");
                if (parts.length < 3) {
                    System.err.println("跳过格式错误行: " + line);
                    continue;
                }
                String id = parts[0].trim();
                String name = parts[1].trim();
                int totalScore = Integer.parseInt(parts[2].trim());
                students.add(new Student(id, name, totalScore));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }finally {
// 释放资源
            if (br != null) {
                try {
                    br.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }

        // 2. 成绩排名：根据总分从高到低排序
        Collections.sort(students, new Comparator<>() {
            @Override
            public int compare(Student s1, Student s2) {
                return s2.getTotalScore() - s1.getTotalScore();
            }
        });
        // 3. 结果输出：将统计结果写入report.txt
        BufferedWriter bw = null;
        try{
            bw=new BufferedWriter(new FileWriter(outputFile));
            bw.write("名次\t学号\t姓名\t总成绩");// 写入表头
            bw.newLine();
            int rank = 1;
            for (Student s : students) {
                // 格式：排名、学号、姓名、总成绩（用制表符分隔，清晰易读）
                bw.write(rank + "\t" + s.getId() + "\t" + s.getName() + "\t" + s.getTotalScore());
                bw.newLine();
                rank++;
            }

            System.out.println("成绩排名已写入 " + outputFile);
        } catch (Exception e) {
            e.printStackTrace();
        }finally {
// 释放资源
            if (bw != null) {
                try {
                    bw.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}

