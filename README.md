# tx-download
bilibili download

# 查看可下载视频信息
lux -i https://www.bilibili.com/video/BV1pi4y1P76P

# 下载视频
lux -c bilibili_cookie.txt -f 80-7 https://www.bilibili.com/video/BV1pi4y1P76P -o download

-c cookie文件
-f 视频格式，通过lux -i 获取
-o 指定下载路径
