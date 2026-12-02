package com.yellres.biliscout.bilibili;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.yellres.biliscout.exception.BilibiliApiException;

import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.JsonNode;

public class CommentConverterTest {
    @Test
    void testVideoComment() {
        String str = """
                { "rpid": 123456, "ctime": 1700000000, "content": { "message": "测试评论" } }
                """;
        JsonNode item = new ObjectMapper().readTree(str);
        VideoComment cmt = CommentConverter.fromItem(item);
        assertEquals(123456, cmt.commentId());
        assertEquals("测试评论", cmt.content());
        assertEquals(1700000000, cmt.postedAt());
    }

    @Test
    void testVideoCommentWithoutMessage() {
        String str = """
                { "rpid": 123456, "ctime": 1700000000}
                """;
        JsonNode item = new ObjectMapper().readTree(str);
        VideoComment cmt = CommentConverter.fromItem(item);
        assertEquals(123456, cmt.commentId());
        assertEquals("", cmt.content());
        assertEquals(1700000000, cmt.postedAt());
    }

    @Test
    void testEmptyVideoComment() {
        String str = """
                { "code": 0, "data": {} }
                """;
        JsonNode item = new ObjectMapper().readTree(str);
        List<VideoComment> list = CommentConverter.fromResponse(item);
        assertEquals(0, list.size());
    }

    @Test
    void testGetVideoComment() {
        String str = """
                            { "code": 0, "data": {    "replies": [
                  { "rpid": 111111, "ctime": 1700000000, "content": { "message": "第一条评论" } },
                  { "rpid": 222222, "ctime": 1700000100, "content": { "message": "第二条评论" } }
                ]} }
                            """;
        JsonNode item = new ObjectMapper().readTree(str);
        List<VideoComment> list = CommentConverter.fromResponse(item);
        assertEquals(2, list.size());
        assertEquals(222222, list.get(1).commentId());
        assertEquals("第二条评论", list.get(1).content());

    }

    @Test
    void testGetVideoCommentErr() {
        String str = """
                { "code": -412, "message": "请求被拦截" }
                """;
        JsonNode item = new ObjectMapper().readTree(str);
        assertThrows(BilibiliApiException.class, () -> CommentConverter.fromResponse(item));

    }
}
