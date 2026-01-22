package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.Lens;

public interface LensRepository extends JpaRepository<Lens, Long> {
}
