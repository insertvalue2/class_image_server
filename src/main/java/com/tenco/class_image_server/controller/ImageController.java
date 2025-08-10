package com.tenco.class_image_server.controller;

import com.tenco.class_image_server.dto.ImageDetailResponseDto;
import com.tenco.class_image_server.dto.ImageRequestDto;
import com.tenco.class_image_server.dto.ImageResponseDto;
import com.tenco.class_image_server.services.ImageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.w3c.dom.stylesheets.LinkStyle;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@RestController // @Controller + @ResponseBody
@RequestMapping("/api/images")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ImageController {

    private final ImageService imageService;

    // 이미지 업로드
    @PostMapping
    public ResponseEntity<ImageResponseDto> uploadImage(
            @RequestBody ImageRequestDto requestDto) {

        ImageResponseDto savedImageDto = imageService.saveImage(requestDto);
        return ResponseEntity.ok(savedImageDto);
    }

    // 전체 이미지 조회
    @GetMapping
    public ResponseEntity<List<ImageResponseDto>> getAllImages() {
        List<ImageResponseDto> images = imageService.getAllImage();
        return ResponseEntity.ok(images);
    }

    // 특정 id로 이미지 상세 조회
    // api/images/1
    @GetMapping("/{id}")
    public ResponseEntity<ImageDetailResponseDto> getImageById(@PathVariable Long id) {
        Optional<ImageDetailResponseDto> image = imageService.getImageDetailById(id);
        if(image.isPresent()) {
            return ResponseEntity.ok(image.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteImage(@PathVariable Long id) {
        imageService.deleteImage(id);
        return ResponseEntity.ok().build();
    }

}
