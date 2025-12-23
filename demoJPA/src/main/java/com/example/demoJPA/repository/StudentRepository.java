package com.example.demoJPA.repository;

import com.example.demoJPA.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student,Integer> {

    List<Student> findBytech(String str);

    @Query(nativeQuery = true,
            value="SELECT*FROM student WHERE gender=:gender AND tech=:tech")
    List<Student> findBygenderandtech(@Param("gender")String gender,
                                            @Param("tech")String tech);
}
