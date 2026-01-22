package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.Frame;

public interface FrameRepository extends JpaRepository<Frame, Long> {
}
