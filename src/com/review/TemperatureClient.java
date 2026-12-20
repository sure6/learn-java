package com.review;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class TemperatureClient {
    private static final String SERVER_HOST = "localhost";
    private static final int SERVER_PORT = 8888;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== 温度转换客户端 ===");
        System.out.print("请输入摄氏温度: ");

        try {
            double celsius = scanner.nextDouble();

            try (
                    Socket socket = new Socket(SERVER_HOST, SERVER_PORT);
                    PrintWriter writer = new PrintWriter(
                            socket.getOutputStream(), true);
                    BufferedReader reader = new BufferedReader(
                            new InputStreamReader(socket.getInputStream()))
            ) {
                // 发送摄氏温度到服务器
                writer.println(celsius);
                System.out.println("已发送摄氏温度: " + celsius);

                // 接收服务器返回的华氏温度
                String response = reader.readLine();
                if (response != null) {
                    if (response.startsWith("错误")) {
                        System.err.println("服务器响应: " + response);
                    } else {
                        double fahrenheit = Double.parseDouble(response);
                        System.out.printf("转换后的华氏温度: %.2f°F%n", fahrenheit);
                    }
                }
            } catch (IOException e) {
                System.err.println("连接服务器失败: " + e.getMessage());
                e.printStackTrace();
            }
        } catch (Exception e) {
            System.err.println("输入错误，请输入有效的数字: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
