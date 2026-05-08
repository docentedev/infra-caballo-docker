package com.duocuc.mscaballo.repository;

import com.duocuc.mscaballo.entity.Horse;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HorseRepository extends JpaRepository<Horse, Long> {
}
