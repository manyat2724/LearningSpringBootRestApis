package com.manya.LearningRESTAPIs.repository;

import com.manya.LearningRESTAPIs.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
//Data access Layer
@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {


}
