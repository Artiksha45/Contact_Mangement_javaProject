package com.crud.project.studentRep;

import com.crud.project.model.student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRep extends JpaRepository<student,Integer> {
}
