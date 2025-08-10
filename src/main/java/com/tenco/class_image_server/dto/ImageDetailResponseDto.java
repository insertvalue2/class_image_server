package com.tenco.class_image_server.dto;

import com.tenco.class_image_server.entity.Image;
import lombok.Data;

@Data
public class ImageDetailResponseDto {

    private Long id;
    private String fileName;
    private String imageData; // Base64 데이터 포함

    // Image 엔티티에서 ---> ImageDetailResponseDto 객체를 생성하는 메서드 만들기
    public static ImageDetailResponseDto fromEntity(Image image) {
        ImageDetailResponseDto dto = new ImageDetailResponseDto();
        dto.setId(image.getId());
        dto.setFileName(image.getFileName());
        dto.setImageData(image.getImageData());
        return  dto;
    }

}
