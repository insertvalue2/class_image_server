package com.tenco.class_image_server.dto;

import com.tenco.class_image_server.entity.Image;
import lombok.Data;

@Data
public class ImageRequestDto {

    /**
     * p_001.jpg, a.png
     */
    private String fileName;

    /**
     * Base64로 인코딩된 이미지 데이터
     * Flutter 에서 이미지를 Base64로 변환하여 전송할 예정
     * 예: "data:image/jpeg;base64,/TwffajADFdadsff"
     *
     */
    private String imageData;

    /**
     *  DTO 를 Entity로 변환하는 메서드 설계
     */
    public Image toEntity() {
        Image image = new Image();
        image.setFileName(this.fileName);
        image.setImageData(this.imageData);
        return image;
    }
}
