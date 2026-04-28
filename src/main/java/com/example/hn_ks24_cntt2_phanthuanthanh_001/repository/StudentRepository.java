package com.example.hn_ks24_cntt2_phanthuanthanh_001.repository;

import com.example.hn_ks24_cntt2_phanthuanthanh_001.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    Page<Student> findByFullNameContainingIgnoreCaseOrStudentCodeContainingIgnoreCase(
            String fullName, String studentCode, Pageable pageable);
}