package com.tenco.class_image_server.repository;

import com.tenco.class_image_server.entity.Image;
import jakarta.persistence.EntityManager;
import jdk.jfr.Registered;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ImageRepository extends JpaRepository<Image, Long> {

    // save(image) - 이미지 저장
    // findById(id) - ID로 이미지 찾기
    // findAll() - 모든 이미지 찾기
    // deleteById(id) - ID로 이미지 삭제
    // count()       - 전체 이미지 개수

    // 필요하다면 직접 정의 (네이티브 쿼리, jpql, 네임드 쿼리, querydsl ....)

}
