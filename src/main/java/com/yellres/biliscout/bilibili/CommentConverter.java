package com.yellres.biliscout.bilibili;

import java.util.ArrayList;
import java.util.List;

import tools.jackson.databind.JsonNode;

public class CommentConverter {
    public static VideoComment fromItem(JsonNode item) {
        long commentId = item.path("rpid").asLong();
        String content = item.path("content").path("message").asString();
        long postedAt = item.path("ctime").asLong();

        return new VideoComment(commentId, content, postedAt);

    }

    public static List<VideoComment> fromResponse(JsonNode response) {
        List<VideoComment> list = new ArrayList<>();

        for (JsonNode item : response.path("data").path("replies")) {
            list.add(fromItem(item));
        }

        return list;
    }
}
