package com.taxiao.download.utils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.concurrent.*;

/**
 * @Author: taxiao
 * @Date: 2025/10/20 14:43
 * CSDN:http://blog.csdn.net/yin13753884368/article
 * Github:https://github.com/taxiao213
 */
public class CommandUtil {


    /**
     * 执行命令并返回结果
     *
     * @param command 命令数组
     * @param timeout 超时时间（秒）
     * @return 命令执行结果
     */
    public static ProcessResult executeCommand(String command, long timeout) throws Exception {

        Process process = Runtime.getRuntime().exec(command);
        ProcessResult result = new ProcessResult();

        // 使用线程池处理流
        ExecutorService executor = Executors.newFixedThreadPool(2);

        Future<?> outputFuture = executor.submit(() -> {
            result.output = readStream(process.getInputStream());
        });

        Future<?> errorFuture = executor.submit(() -> {
            result.error = readStream(process.getErrorStream());
        });

        // 等待命令完成
        if (timeout > 0) {
            if (!process.waitFor(timeout, TimeUnit.SECONDS)) {
                process.destroy();
                throw new TimeoutException("命令执行超时");
            }
        } else {
            process.waitFor();
        }

        // 获取退出码
        result.exitCode = process.exitValue();

        // 等待流读取完成
        outputFuture.get(2, TimeUnit.SECONDS);
        errorFuture.get(2, TimeUnit.SECONDS);

        executor.shutdown();
        return result;
    }

    public static String commandWithFile(  String param1/*, String param2, String param3, String param4*/) {
        ProcessBuilder processBuilder = new ProcessBuilder("/bin/bash","-c",   param1 );
        return getCmdResult(processBuilder);
    }


    private static String getCmdResult(ProcessBuilder processBuilder) {
        StringBuilder builder = new StringBuilder();
        try {
            Process process = processBuilder.start();
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
                builder.append(line);
            }
            int exitCode = process.waitFor();
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
        return builder.toString();
    }

    /**
     * 读取流内容到字符串
     *
     * @param inputStream 输入流
     * @return 流内容字符串
     */
    private static String readStream(InputStream inputStream) {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            StringBuilder content = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append(System.lineSeparator());
            }
            return content.toString().trim();
        } catch (IOException e) {
            return "读取流时出错: " + e.getMessage();
        }
    }
}
