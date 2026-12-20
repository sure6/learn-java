package com.review;

import java.io.*;
import java.net.*;

public class TemperatureServer {
    private static final int PORT = 8888;

    public static void main(String[] args) {
        System.out.println("温度转换服务器启动...");

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("服务器监听端口: " + PORT);

            while (true) {
                // 接受客户端连接
                Socket clientSocket = serverSocket.accept();
                System.out.println("客户端连接成功: " + clientSocket.getInetAddress());

                // 为每个客户端创建一个线程处理
                new Thread(new ClientHandler(clientSocket)).start();
            }
        } catch (IOException e) {
            System.err.println("服务器异常: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // 客户端处理线程类
    static class ClientHandler implements Runnable {
        private Socket socket;

        public ClientHandler(Socket socket) {
            this.socket = socket;
        }

        @Override
        public void run() {
            try (
                    BufferedReader reader = new BufferedReader(
                            new InputStreamReader(socket.getInputStream()));
                    PrintWriter writer = new PrintWriter(
                            socket.getOutputStream(), true)
            ) {
                // 读取客户端发送的摄氏温度
                String celsiusStr = reader.readLine();
                if (celsiusStr != null) {
                    try {
                        double celsius = Double.parseDouble(celsiusStr);
                        System.out.println("收到摄氏温度: " + celsius);

                        // 转换为华氏温度
                        double fahrenheit = celsius * 9.0 / 5.0 + 32;
                        System.out.println("转换后华氏温度: " + fahrenheit);

                        // 发送结果给客户端
                        writer.println(fahrenheit);
                    } catch (NumberFormatException e) {
                        writer.println("错误: 无效的温度值");
                        System.err.println("无效的温度值: " + celsiusStr);
                    }
                }
            } catch (IOException e) {
                System.err.println("处理客户端请求时出错: " + e.getMessage());
            } finally {
                try {
                    socket.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}