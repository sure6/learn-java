package com.review;

import java.io.*;
import java.text.DecimalFormat;
import java.util.*;

/**
 * 学生成绩统计分析系统
 * 主要功能：读取成绩文件、统计课程信息、学生排名、生成报告
 */
public class ScoreAnalyzer {
    // 存储所有学生信息
    private List<Student> students = new ArrayList<>();
    // 格式化工具
    private static final DecimalFormat DF = new DecimalFormat("#.00");

    /**
     * 从文件读取学生成绩数据
     * @param filePath 文件路径
     * @throws IOException 文件读写异常
     */
    public void readData(String filePath) throws IOException {
        File file = new File(filePath);
        if (!file.exists()) {
            throw new FileNotFoundException("文件不存在: " + filePath);
        }

        students.clear(); // 清空原有数据

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            boolean isFirstLine = true;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                // 跳过空行
                if (line.trim().isEmpty()) {
                    continue;
                }

                // 跳过表头
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }

                // 解析数据行
                try {
                    Student student = parseStudentData(line);
                    if (student != null) {
                        students.add(student);
                    }
                } catch (Exception e) {
                    System.err.println("警告：第" + lineNumber + "行数据格式错误，已跳过: " + line);
                    System.err.println("错误信息: " + e.getMessage());
                }
            }
        }

        System.out.println("成功读取 " + students.size() + " 名学生数据");
    }

    /**
     * 解析一行学生数据
     * @param line 数据行
     * @return Student对象，解析失败返回null
     */
    private Student parseStudentData(String line) {
        String[] parts = line.split(",");

        // 检查字段数量
        if (parts.length != 5) {
            throw new IllegalArgumentException("字段数量不正确，需要5个字段，实际" + parts.length + "个");
        }

        // 去除首尾空格
        String id = parts[0].trim();
        String name = parts[1].trim();

        // 解析成绩
        try {
            int chinese = Integer.parseInt(parts[2].trim());
            int math = Integer.parseInt(parts[3].trim());
            int english = Integer.parseInt(parts[4].trim());

            // 验证成绩范围（0-100）
            if (chinese < 0 || chinese > 100 || math < 0 || math > 100 || english < 0 || english > 100) {
                throw new IllegalArgumentException("成绩必须在0-100之间");
            }

            return new Student(id, name, chinese, math, english);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("成绩必须为数字", e);
        }
    }

    /**
     * 统计各门课程的信息
     * @return Map<String, double[]> key为课程名，value为[最高分, 最低分, 平均分]
     */
    public Map<String, double[]> analyzeCourses() {
        if (students.isEmpty()) {
            System.out.println("没有学生数据可分析");
            return new HashMap<>();
        }

        Map<String, double[]> courseStats = new LinkedHashMap<>();

        // 初始化统计数据
        int[] chineseScores = new int[students.size()];
        int[] mathScores = new int[students.size()];
        int[] englishScores = new int[students.size()];

        // 收集所有成绩
        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);
            chineseScores[i] = s.getChinese();
            mathScores[i] = s.getMath();
            englishScores[i] = s.getEnglish();
        }

        // 计算各科统计信息
        courseStats.put("语文", calculateStats(chineseScores));
        courseStats.put("数学", calculateStats(mathScores));
        courseStats.put("英语", calculateStats(englishScores));

        return courseStats;
    }

    /**
     * 计算一门课程的统计数据
     * @param scores 成绩数组
     * @return double[]{最高分, 最低分, 平均分}
     */
    private double[] calculateStats(int[] scores) {
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        int sum = 0;

        for (int score : scores) {
            max = Math.max(max, score);
            min = Math.min(min, score);
            sum += score;
        }

        double average = (double) sum / scores.length;
        return new double[]{max, min, average};
    }

    /**
     * 对学生进行排名（按总分从高到低）
     * @return 排名列表，每个元素为[名次, 学号, 姓名, 总分]
     */
    public List<String[]> getRanking() {
        if (students.isEmpty()) {
            return new ArrayList<>();
        }

        // 创建副本并排序
        List<Student> sortedStudents = new ArrayList<>(students);
        Collections.sort(sortedStudents, new Comparator<Student>() {
            @Override
            public int compare(Student s1, Student s2) {
                // 按总分从高到低排序
                return Integer.compare(s2.getTotalScore(), s1.getTotalScore());
            }
        });

        // 生成排名列表
        List<String[]> ranking = new ArrayList<>();
        for (int i = 0; i < sortedStudents.size(); i++) {
            Student s = sortedStudents.get(i);
            String[] rankInfo = {
                    String.valueOf(i + 1),          // 名次
                    s.getId(),                       // 学号
                    s.getName(),                     // 姓名
                    String.valueOf(s.getTotalScore()) // 总分
            };
            ranking.add(rankInfo);
        }

        return ranking;
    }

    /**
     * 在控制台打印课程统计信息
     */
    public void printCourseStats() {
        System.out.println("\n===== 课程统计 =====");
        Map<String, double[]> stats = analyzeCourses();

        for (Map.Entry<String, double[]> entry : stats.entrySet()) {
            String courseName = entry.getKey();
            double[] data = entry.getValue();
            System.out.printf("%s -> 最高分:%.0f, 最低分:%.0f, 平均分:%s\n",
                    courseName, data[0], data[1], DF.format(data[2]));
        }
    }

    /**
     * 在控制台打印学生排名
     */
    public void printRanking() {
        System.out.println("\n===== 学生总分排名 =====");
        List<String[]> ranking = getRanking();

        for (String[] rankInfo : ranking) {
            System.out.printf("第%s名: %s %s 总分:%s\n",
                    rankInfo[0], rankInfo[1], rankInfo[2], rankInfo[3]);
        }
    }

    /**
     * 生成完整的统计报告并写入文件
     * @param outputPath 输出文件路径
     * @throws IOException 文件写入异常
     */
    public void generateReport(String outputPath) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath))) {
            // 写入标题
            writer.write("========== 学生成绩统计分析报告 ==========");
            writer.newLine();
            writer.write("生成时间: " + new Date());
            writer.newLine();
            writer.write("学生总人数: " + students.size());
            writer.newLine();
            writer.write("=========================================");
            writer.newLine();
            writer.newLine();

            // 写入课程统计
            writer.write("【课程统计】");
            writer.newLine();
            Map<String, double[]> stats = analyzeCourses();
            for (Map.Entry<String, double[]> entry : stats.entrySet()) {
                String courseName = entry.getKey();
                double[] data = entry.getValue();
                writer.write(String.format("%s: 最高分=%.0f, 最低分=%.0f, 平均分=%s",
                        courseName, data[0], data[1], DF.format(data[2])));
                writer.newLine();
            }
            writer.newLine();

            // 写入分隔线
            writer.write("-----------------------------------------");
            writer.newLine();
            writer.newLine();

            // 写入学生排名
            writer.write("【学生排名（按总分从高到低）】");
            writer.newLine();
            writer.write(String.format("%-6s %-8s %-10s %-8s %-10s", "名次", "学号", "姓名", "总分", "平均分"));
            writer.newLine();
            writer.write("------------------------------------------------------------");
            writer.newLine();

            // 获取排名列表
            List<Student> sortedStudents = new ArrayList<>(students);
            Collections.sort(sortedStudents, (s1, s2) ->
                    Integer.compare(s2.getTotalScore(), s1.getTotalScore()));

            for (int i = 0; i < sortedStudents.size(); i++) {
                Student s = sortedStudents.get(i);
                writer.write(String.format("%-6d %-8s %-10s %-8d %-10s",
                        i + 1, s.getId(), s.getName(), s.getTotalScore(), s.getFormattedAverage()));
                writer.newLine();
            }

            writer.newLine();
            writer.write("=========================================");
            writer.newLine();
            writer.write("报告生成完毕！");
            writer.newLine();
        }

        System.out.println("\n统计报告已生成: " + outputPath);
    }

    /**
     * 获取所有学生信息（用于测试）
     */
    public List<Student> getStudents() {
        return new ArrayList<>(students);
    }

    /**
     * 主方法 - 程序入口
     */
    public static void main(String[] args) {
        ScoreAnalyzer analyzer = new ScoreAnalyzer();
        String inputFile = "scores.txt";
        String outputFile = "report.txt";

        try {
            // 1. 读取数据
            System.out.println("正在读取数据文件: " + inputFile);
            analyzer.readData(inputFile);

            // 2. 在控制台输出统计信息
            analyzer.printCourseStats();
            analyzer.printRanking();

            // 3. 生成报告文件
            analyzer.generateReport(outputFile);

            System.out.println("\n程序执行完毕！");

        } catch (FileNotFoundException e) {
            System.err.println("错误: " + e.getMessage());
            System.err.println("请确保在项目根目录下创建 scores.txt 文件");
            System.err.println("文件格式示例:");
            System.err.println("学号,姓名,语文,数学,英语");
            System.err.println("1001,张三,85,90,78");
        } catch (IOException e) {
            System.err.println("IO错误: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("程序执行出错: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
