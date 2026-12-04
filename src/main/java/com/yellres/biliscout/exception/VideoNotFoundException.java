package com.yellres.biliscout.exception;

public class VideoNotFoundException extends RuntimeException {

    public VideoNotFoundException(String bvid) {
        super("视频没有找到 " + bvid);
    }

}
