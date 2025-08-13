package com.codingshuttel.LearningRESTAPIs.repository;

import com.codingshuttel.LearningRESTAPIs.entity.Students;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Students,Long> {
}
