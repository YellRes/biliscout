package com.yellres.biliscout.bilibili;

import java.util.ArrayList;
import java.util.List;

import com.yellres.biliscout.exception.BilibiliApiException;

import tools.jackson.databind.JsonNode;

public class CommentConverter {
    public static VideoComment fromItem(JsonNode item) {
        long commentId = item.path("rpid").asLong();
        String content = item.path("content").path("message").asString();
        long postedAt = item.path("ctime").asLong();

        return new VideoComment(commentId, content, postedAt);

    }

    public static List<VideoComment> fromResponse(JsonNode response) {

        if (response == null || !response.path("code").isIntegralNumber()) {
            throw new IllegalArgumentException("评论详情响应缺少有效的 code");
        }

        int code = response.path("code").asInt();
        if (code != 0) {
            String message = response.path("message").asString("获取评论失败");
            throw new BilibiliApiException(code, message);
        }
        List<VideoComment> list = new ArrayList<>();

        for (JsonNode item : response.path("data").path("replies")) {
            list.add(fromItem(item));
        }

        return list;
    }
}
