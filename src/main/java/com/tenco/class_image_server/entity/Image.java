package com.tenco.class_image_server.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Image {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 파일이름
    private String fileName;

    // 이미지 데이터 : Base64 형태로 변환된 이미지
    // @Lob 는 큰 데이터를 저장할 때 사용 ( Blob, Text )
    @Lob
    private String imageData;


}
