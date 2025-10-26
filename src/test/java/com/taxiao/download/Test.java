package com.taxiao.download;

import com.taxiao.download.utils.CommandUtil;
import com.taxiao.download.utils.ProcessResult;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * @Author: taxiao
 * @Date: 2025/10/20 14:17
 * CSDN:http://blog.csdn.net/yin13753884368/article
 * Github:https://github.com/taxiao213
 */
public class Test {

    public static String ROOT_PATH = System.getProperty("user.dir");
    private String COOKIE_PATH = ROOT_PATH + File.separator + "bilibili_cookie.txt";
    private String LUX_PATH = ROOT_PATH + File.separator + "src/main/resources/tools/mac/lux";
    //    private String VIDEO_TYPE = "32-12";
    private String VIDEO_TYPE_32 = "32-7";
    private String VIDEO_TYPE_80 = "80-7";
    private String VIDEO_TYPE_64 = "64-7";
    //    private String OUT_DIR_NAME = "Andrej_Karpathy";
    private String OUT_DIR_NAME = ROOT_PATH + File.separator + "Andrej_Karpathy";

    //    @org.junit.Test
    public void test11() {
        String parentPath = "/Users/hanqq/Documents/taxiao/work/video/ios/iOS零基础开发";
        String sp = "BBCo - iOS开发零基础教程 Swift Hello World (2021最新，长期更新)";
        String sp1 = "BBCo - iOS开发零基础教程 Swift Hello World \\(2021最新，长期更新\\)";
        File parentFile = new File(parentPath);
        if (parentFile.exists() && parentFile.isDirectory()) {
            File[] files = parentFile.listFiles();
            for (int i = 0; i < files.length; i++) {
                File currenFile = files[i];
                if (currenFile.exists()) {
                    String name = currenFile.getName();
                    if (name.endsWith("mp4") && name.contains(sp)) {
                        File destFile = new File(parentFile, "iOS开发" + name.split(sp1)[1]);
                        currenFile.renameTo(destFile);
                    }
                }
            }
        }
    }

    private static void renameFile() {
        String inputDirPath = System.getProperty("user.dir") + File.separator + "c2";
        String outDirPath = System.getProperty("user.dir") + File.separator + "out";
        File inputDir = new File(inputDirPath);
        if (inputDir.exists()) {
            File[] files = inputDir.listFiles();
            for (File file : files) {
                if (file.exists()) {
                    String name = file.getName();
                    String destName = name.replace("out", "");
                    file.renameTo(new File(outDirPath + File.separator + destName));
                }
            }
        }
    }

    private static void test9() {
        String rootPath = "E:/aaa";
        File file = new File(rootPath);
        System.out.println(System.getProperty("file.encoding"));
        if (file.exists() && file.isDirectory()) {
            File[] files = file.listFiles();
            if (files != null) {
                for (int i = 0; i < files.length; i++) {
                    File listFiles = files[i];
                    if (listFiles.isFile()) {
                        String cdName = listFiles.getName();
                        if (cdName.contains("崔")) {
                            int lastIndexOf = cdName.lastIndexOf("崔");
                            String substring = cdName.substring(lastIndexOf);
                            listFiles.renameTo(new File(rootPath, "育儿_" + substring));
                            System.out.println("listFiles：" + substring);
                        }
                    }
                }
            }
        }
    }


    /**
     * dom4j
     * 查看可下载视频信息
     * lux -i https://www.bilibili.com/video/BV1pi4y1P76P
     * <p>
     * 下载指定格式的视频，下载1080p，需要携带cookie
     * lux -c bilibili_cookie.txt -f 80-7 https://www.bilibili.com/video/BV1pi4y1P76P
     * --output-path value, -o value
     *
     * @throws Exception
     */
    @org.junit.Test
    public void testDownload() throws InterruptedException {
        // 下载1080p 视频，bilibili_cookie.txt 是cookie内容
        String command = String.format("\"%s\" -c \"%s\" -f \"%s\" -o \"%s\" ", LUX_PATH, COOKIE_PATH, VIDEO_TYPE_32, OUT_DIR_NAME);
        String urlPath = " \"https://www.bilibili.com/video/BV11yHXeuE9d?p=%s\" ";
        ScheduledExecutorService executorService = Executors.newScheduledThreadPool(4);
        File outDir = new File(OUT_DIR_NAME);
        if (!outDir.exists()) {
            outDir.mkdirs();
        }

        for (int i = 1; i < 2; i++) {
            try {
                executorService.execute(() -> {
//                        String commandPath = command + String.format(urlPath, i);
                    String commandPath = command + String.format(" \"%s\"", "https://www.bilibili.com/video/BV1TKWRz3EYT");
                    System.out.println(commandPath);
                    CommandUtil.commandWithFile(commandPath);
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        executorService.awaitTermination(Integer.MAX_VALUE, TimeUnit.SECONDS);
    }

    public static void cpFile() throws Exception {

        String rootPath = "/Users/hanqq/Documents/taxiao/work/project/java/download/web_project1/公共基础-高数";
        String outPath = "/Users/hanqq/Documents/taxiao/work/project/java/download/web_project1/c2";
        File file = new File(rootPath);
        if (file.exists() && file.isDirectory()) {
            File[] files = file.listFiles();
            if (files != null && files.length > 0) {
                for (int i = 0; i < files.length; i++) {
                    File inFile = files[i];
                    if (!(inFile.getName().contains("[0]") || inFile.getName().contains("[1]")) && inFile.getName().endsWith(".mp4")) {
                        int startIndex = inFile.getName().indexOf("P");
                        String newFileName = inFile.getName().substring(startIndex).trim();
                        FileInputStream fileInputStream = new FileInputStream(inFile);
                        // 使用BufferedInputStream来提高效率
                        BufferedInputStream bis = new BufferedInputStream(fileInputStream);
                        // 输出流到保存文件
                        FileOutputStream fos = new FileOutputStream(new File(outPath, newFileName));
                        int bytes = 0;
                        byte[] buffer = new byte[1024];
                        while ((bytes = bis.read(buffer)) != -1) {
                            fos.write(buffer, 0, bytes);
                        }
                        // 关闭流
                        fos.close();
                        bis.close();
                    }
                }
            }
        }
    }

    // 将文件重命名
    public static void cpFile2() throws Exception {

        String rootPath = "/Users/hanqq/Documents/taxiao/work/project/java/download/web_project1/公共基础-高数";
        String outPath = "/Users/hanqq/Documents/taxiao/work/project/java/download/web_project1/c2";
        File file = new File(rootPath);
        if (file.exists() && file.isDirectory()) {
            File[] files = file.listFiles();
            if (files != null && files.length > 0) {
                if (!new File(outPath).exists()) {
                    new File(outPath).mkdirs();
                }
                Executors.newSingleThreadExecutor().execute(new Runnable() {
                    @Override
                    public void run() {
                        while (Arrays.stream(files).iterator().hasNext()) {
                            File inFile = Arrays.stream(files).iterator().next();
                            if (inFile.getName().contains("P")) {
                                int startIndex = inFile.getName().indexOf("P");
                                String newFileName = inFile.getName().substring(startIndex).trim().replace(" ", "");
                                try {
                                    FileInputStream fileInputStream = new FileInputStream(inFile);
                                    // 使用BufferedInputStream来提高效率
                                    BufferedInputStream bis = new BufferedInputStream(fileInputStream);
                                    // 输出流到保存文件
                                    FileOutputStream fos = new FileOutputStream(new File(outPath, newFileName));
                                    int bytes = 0;
                                    byte[] buffer = new byte[1024 * 4];
                                    while ((bytes = bis.read(buffer)) != -1) {
                                        fos.write(buffer, 0, bytes);
                                    }
                                    // 关闭流
                                    fos.close();
                                    bis.close();
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                                System.out.println("输出end : " + newFileName);
                                inFile.delete();
                            }
                        }
                    }
                });
            }
        }
    }


    public static void test72() throws Exception {
        Runtime runtime = Runtime.getRuntime();
        String rootPath = "/Users/hanqq/Documents/taxiao/work/project/java/download/web_project1/mac/ffmpeg ";
        String srcFilePath = "/Users/hanqq/Documents/taxiao/work/project/java/download/web_project1/c2/";
        String generatePath = "/Users/hanqq/Documents/taxiao/work/project/java/download/web_project1/out/";
        String runtimePath = " -i %s -i %s -vcodec copy -acodec copy %s.mp4";
        File file = new File(srcFilePath);
        if (file.exists() && file.isDirectory()) {
            File[] files = file.listFiles();
            HashMap<String, String> mapVideo = new HashMap<>();
            HashMap<String, String> mapAudio = new HashMap<>();
            for (int i = 0; i < files.length; i++) {
                File video = files[i];
                if (video.getName().contains("[0]")) {
                    int videoLength = video.getName().lastIndexOf("[0]");
                    String name = video.getName().substring(0, videoLength);
                    String nameResult = name.replace(" ", "\\ ").replace("(", "\\(").replace(")", "\\)");
                    String videoResult = video.getAbsolutePath().replace("(", "\\(").replace(")", "\\)");
//                            .replace("[", "\\[").replace("]", "\\]");
//                    replace(" ", "\\ ")
                    System.out.println(nameResult);
                    System.out.println(videoResult);
                    mapVideo.put(nameResult, videoResult);
                } else if (video.getName().contains("[1]")) {
                    int audioLength = video.getName().lastIndexOf("[1]");
                    String name = video.getName().substring(0, audioLength);
                    String nameResult = name.replace(" ", "\\ ").replace("(", "\\(").replace(")", "\\)");
                    String videoResult = video.getAbsolutePath().replace("(", "\\(").replace(")", "\\)");
//                            .replace("[", "\\[").replace("]", "\\]");
//                    .replace(" ", "\\ ")
                    System.out.println(nameResult);
                    System.out.println(videoResult);
                    mapAudio.put(nameResult, videoResult);
                }
            }
            File generateFile = new File(generatePath);
            if (!generateFile.exists()) {
                generateFile.mkdir();
            }
            File deskFile = new File("/Users/hanqq/Desktop/1.txt");
//            FileOutputStream outputStream = new FileOutputStream(deskFile);
            FileWriter fileWriter = new FileWriter(deskFile);
            if (!mapVideo.isEmpty()) {
                ExecutorService executor = Executors.newSingleThreadExecutor();
                executor.execute(new Runnable() {
                    @Override
                    public void run() {
                        try {
                            Set<String> stringVideo = mapVideo.keySet();
                            for (String st : stringVideo) {
                                String videoFile = mapVideo.get(st);
                                String audioFile = mapAudio.get(st);
                                st = st.substring(st.indexOf("_") + 1);
                                // /Users/hanqq/Documents/taxiao/work/project/java/download/web_project1/ffmpeg  -i  /Users/hanqq/Documents/taxiao/work/video/ios/swift实战/zz/07_Swift实战项目\ P1\ day1-01-\(了解\)Swift的介绍\[0\].mp4  -i  /Users/hanqq/Documents/taxiao/work/video/ios/swift实战/zz/07_Swift实战项目\ P1\ day1-01-\(了解\)Swift的介绍\[1\].m4a -vcodec copy -acodec copy /Users/hanqq/Documents/taxiao/work/video/ios/swift实战/合成/07_Swift实战项目\ P1\ day1-01-\(了解\)Swift的介绍.mp4
                                String cmd = rootPath + String.format(runtimePath, videoFile, audioFile, generatePath + st);
                                System.out.println(cmd);
                                fileWriter.write(cmd);
                                fileWriter.write("\r\n");
                                fileWriter.flush();

//                                String cmdd = new String(cmd.getBytes("gbk"), StandardCharsets.UTF_8);
                                Process exec = runtime.exec(cmd);
//                                exec.waitFor();
                                InputStream errorStream = exec.getErrorStream();
                                InputStreamReader inputStreamReader = new InputStreamReader(errorStream, StandardCharsets.UTF_8);
                                try {
                                    //用缓冲器读行
                                    BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                                    String line = null;
                                    //结果输出流 直到读完为止
                                    while ((line = bufferedReader.readLine()) != null) {
                                        System.out.println(line);
                                    }
                                    new File(videoFile).delete();
                                    new File(audioFile).delete();
                                } catch (Exception e) {
                                    e.printStackTrace();
                                } finally {
                                    try {
                                        inputStreamReader.close();
                                    } catch (IOException e) {
                                        e.printStackTrace();
                                    }
                                    System.out.println("结束");
                                }
                            }
                            fileWriter.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                            System.out.println("IOException: " + e.getMessage());
                        }
//                        catch (InterruptedException e) {
//                            e.printStackTrace();
//                            System.out.println("InterruptedException: " + e.getMessage());
//                        }
                    }
                });
            }
        }
    }

    /**
     * dom4j
     *
     * @throws Exception
     */
    public static void test71() throws Exception {
        Runtime runtime = Runtime.getRuntime();
        String path = "annie https://www.bilibili.com/video/BV1ax411k7P6?p=2";
        String rootPath = "C:/Software/ffmpeg-2021-01-09-git-2e2891383e-full_build/bin/annie.exe";
        String urlPath = " https://www.bilibili.com/video/BV1ax411k7P6?p=%s";
        ExecutorService executor = Executors.newSingleThreadExecutor();
        executor.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    runtime.exec(rootPath + String.format(urlPath, 46));
                } catch (IOException e) {
                    e.printStackTrace();
                    System.out.println("IOException: " + e.getMessage());
                }
            }
        });
    }

    /**
     * ffmpeg.exe -ss 00:00:00 -i C:\Users\yin13\Desktop\8398395cf966d464a71b7cdded3207e2.mp4 -r 15 aa.gif
     * <p>
     * ffmpeg.exe -ss 00:00:00 -i C:\Users\yin13\Desktop\8398395cf966d464a71b7cdded3207e2.mp4 -vf scale=360:-1  -r 15 aa.gif
     * <p> -vf scale=360:-1设置缩放比
     * <p>
     * ffmpeg -ss 00:00:03 -t 3 -i Test.mov -s 640x360 -r  15  dongtu.gif
     * 1、ffmpeg 是你刚才安装的程序；
     * 2、-ss 00:00:03 表示从第 00 分钟 03 秒开始制作 GIF，如果你想从第 9 秒开始，则输入 -ss 00:00:09，或者 -ss 9，支持小数点，所以也可以输入 -ss 00:00:11.3，或者 -ss 34.6 之类的，如果不加该命令，则从 0 秒开始制作；
     * 3、-t 3 表示把持续 3 秒的视频转换为 GIF，你可以把它改为其他数字，例如 1.5，7 等等，时间越长，GIF 体积越大，如果不加该命令，则把整个视频转为 GIF；
     * 4、-i 表示 invert 的意思吧，转换；
     * 5、Test.mov 就是你要转换的视频，名称最好不要有中文，不要留空格，支持多种视频格式；
     * 6、-s 640x360 是 GIF 的分辨率，视频分辨率可能是 1080p，但你制作的 GIF 可以转为 720p 等，允许自定义，分辨率越高体积越大，如果不加该命令，则保持分辨率不变；
     * 7、-r “15” 表示帧率，网上下载的视频帧率通常为 24，设为 15 效果挺好了，帧率越高体积越大，如果不加该命令，则保持帧率不变；
     * 8、dongtu.gif：就是你要输出的文件，你也可以把它命名为 hello.gif 等等。
     * <p>
     * 图片合并为动图：
     * ffmpeg -threads 2 -r 2 -i %d.jpg 11.gif -y
     * -threads 2：2 以两个线程进行运行， 加快处理的速度。
     * -y 对输出文件进行覆盖
     * -r 2 fps设置为2帧/秒（不同位置有不同含义)
     * -i  %d.jpg 合并的图片文件，图片文件为 1.jpg 2.jpg ….
     */
    public static void ffmpegToGif(String videoPath, String gifPath) throws Exception {
        Runtime runtime = Runtime.getRuntime();
        String rootPath = "C:/Software/ffmpeg-2021-01-09-git-2e2891383e-full_build/bin/ffmpeg.exe -ss 00:00:00 -i %s -r 15 %s";
//        String rootPath = "C:/Software/ffmpeg-2021-01-09-git-2e2891383e-full_build/bin/ffmpeg.exe -ss 00:00:00 -i %s -vf scale=360:-1 -r 15 %s";
//        String rootPath = "C:/Software/ffmpeg-2021-01-09-git-2e2891383e-full_build/bin/ffmpeg.exe -ss 00:00:00 -i %s -s 640:360 -r 15 %s";
        ExecutorService executor = Executors.newSingleThreadExecutor();

        executor.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    String command = String.format(rootPath, videoPath, gifPath);
                    System.out.println("命令:" + command);
                    runtime.exec(command);
                    System.out.println("转换完成");
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });
    }

}
