package com.leesure;

import java.io.*;
import java.util.*;
/**
 * 学生实体类，包含学号、姓名、总成绩
 */
class Student {
    private String id;
    private String name;
    private int totalScore;

    public Student(String id, String name, int totalScore) {
        this.id = id;
        this.name = name;
        this.totalScore = totalScore;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getTotalScore() { return totalScore; }

//    @Override
//    public String toString() {
//        return id + "," + name + "," + totalScore;
//    }
}

/**
 * 学生成绩排序系统
 * 功能：读取scores.txt，按总成绩降序排序，输出排名并写入report.txt
 */
public class ScoreSort {


    public static void main(String[] args) {
        String inputFile = "D:\\idea-workspaces\\learn-java\\src\\com\\leesure\\score.txt";
        String outputFile = "report.txt";
        List<Student> students = new ArrayList<>();

        // 1. 读取数据：使用缓冲字符流读取scores.txt
        BufferedReader br = null;
        try  {
            br = new BufferedReader(new FileReader(inputFile));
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
            if (br != null) {
                try {
                    br.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }

        // 检查是否读取到数据
        if (students.isEmpty()) {
            System.out.println("警告：没有读取到任何学生数据，请检查scores.txt内容。");
            // 仍然生成空报告
        }

        // 2. 成绩排名：根据总分从高到低排序
        Collections.sort(students, new Comparator<>() {

            @Override
            public int compare(Student s1, Student s2) {
                return s2.getTotalScore() - s1.getTotalScore();
            }
        });
//        students.sort((s1, s2) -> Integer.compare(s2.getTotalScore(), s1.getTotalScore()));

        // 3. 结果输出：将统计结果写入report.txt
        BufferedWriter bw = null;
        try{
            bw=new BufferedWriter(new FileWriter(outputFile));
            // 写入表头（与题目要求的格式一致：名次、学号、姓名、总成绩）
            bw.write("名次,学号,姓名,总成绩");
            bw.newLine();

            int rank = 1;
            for (Student s : students) {
                // 格式：排名、学号、姓名、总成绩（用制表符分隔，清晰易读）
                bw.write(rank + "," + s.getId() + "," + s.getName() + "," + s.getTotalScore());
                bw.newLine();
                rank++;
            }

            System.out.println("成绩排名已写入 " + outputFile);
        } catch (Exception e) {
            e.printStackTrace();
        }finally {
            if (bw != null) {
                try {
                    bw.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }


//        // 额外：在控制台也输出排名列表，方便查看
//        System.out.println("\n===== 学生成绩排名 =====");
//        System.out.println("名次\t学号\t姓名\t总成绩");
//        int rank = 1;
//        for (Student s : students) {
//            System.out.println(rank + "\t" + s.getId() + "\t" + s.getName() + "\t" + s.getTotalScore());
//            rank++;
//        }
    }
}
