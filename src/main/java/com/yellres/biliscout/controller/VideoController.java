package com.yellres.biliscout.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.yellres.biliscout.common.Result;
import com.yellres.biliscout.service.VideoService;

import jakarta.validation.constraints.NotBlank;

import com.yellres.biliscout.entity.Video;

import java.util.List;

@RestController
public class VideoController {
    private final VideoService videoService;

    public VideoController(VideoService videoService) {
        this.videoService = videoService;
    }

    @PostMapping("/api/videos/search")
    public ResponseEntity<Result<List<Video>>> search(@NotBlank @RequestParam("keyword") String keyword) {
        List<Video> videos = videoService.searchAndSave(keyword);

        return ResponseEntity.ok(new Result<>(0, "success", videos));
    }

    @PostMapping("/api/videos/{bvid}/comments")
    public ResponseEntity<Result<Void>> fetchAndSaveComments(@PathVariable("bvid") String bvid) {
        videoService.fetchAndSaveComments(bvid);

        return ResponseEntity.ok(new Result<>(0, "success", null));
    }
}
