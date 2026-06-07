package com.org.stream.repository;

import com.org.stream.entity.videoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface videoRepository extends JpaRepository<videoEntity, Integer> {

    //
}
