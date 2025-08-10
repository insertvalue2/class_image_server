package com.tenco.class_image_server.dto;

import com.tenco.class_image_server.entity.Image;
import lombok.Data;

@Data
public class ImageResponseDto {

    // 이미지의 고유 ID
    private Long id;
    private String fileName;
    // 1단계에서는 imageData 를 안 내려줄 예정

    // 엔티티를 DTO로 변환하는 기능을 추가
    public static ImageResponseDto fromEntity(Image image) {
        ImageResponseDto dto = new ImageResponseDto();
        dto.setId(image.getId());
        dto.setFileName(image.getFileName());
        return dto;
    }

}
