package com.tnsif.placement.repository;

import com.tnsif.placement.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByHallTicketNo(long hallTicketNo);
    List<Student> findByNameContainingIgnoreCase(String name);
}