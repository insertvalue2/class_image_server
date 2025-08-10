package com.tenco.class_image_server.services;

import com.tenco.class_image_server.dto.ImageDetailResponseDto;
import com.tenco.class_image_server.dto.ImageRequestDto;
import com.tenco.class_image_server.dto.ImageResponseDto;
import com.tenco.class_image_server.entity.Image;
import com.tenco.class_image_server.repository.ImageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ImageService {

    private final ImageRepository imageRepository;

    // 이미지 저장
    public ImageResponseDto saveImage(ImageRequestDto requestDto) {
       Image image = requestDto.toEntity();
       // 데이터베이스 저장
       Image savedImage = imageRepository.save(image);
       // 엔티티에 들어가 데이터를 사용자에게 응답 --> DTO 로 변환해서 응답해야 함
       return ImageResponseDto.fromEntity(savedImage);
    }

    // 모든 이미지 조회 서비스
    public List<ImageResponseDto> getAllImage() {
       List<Image> images = imageRepository.findAll();
       List<ImageResponseDto> dtoList = new ArrayList<>();
       for (Image image : images) {
            dtoList.add(ImageResponseDto.fromEntity(image));
       }
       return dtoList;
    }
    //  1, 2, 3
    // id 요청된 특정 이미지 상세 조회 서비스
    public Optional<ImageDetailResponseDto> getImageDetailById(Long id) {
       Optional<Image> optionalImage = imageRepository.findById(id);
       if (optionalImage.isPresent()) {
           return Optional.of(ImageDetailResponseDto.fromEntity(optionalImage.get()));
       } else {
           return Optional.empty();
       }
    }

    public void deleteImage(Long id) {
        imageRepository.deleteById(id);
    }
}
