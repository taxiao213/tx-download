package com.taxiao.download.utils;

/**
 * @Author: taxiao
 * @Date: 2025/10/20 14:43
 * CSDN:http://blog.csdn.net/yin13753884368/article
 * Github:https://github.com/taxiao213
 */
public class ProcessResult {
    public int exitCode;
    public String output;
    public String error;

    @Override
    public String toString() {
        return "退出码: " + exitCode +
                "\n输出:\n" + output +
                "\n错误:\n" + error;
    }
}
