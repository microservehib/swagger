package org.example.studentmanagement.repository;

import org.example.studentmanagement.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Collection;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

    Student findById(int id);

    // ✅ Custom query to find students by year of birth
    @Query("SELECT s FROM Student s WHERE YEAR(s.dateNaissance) = :year")
    Collection<Student> findStudentsByYear(int year);

    // ✅ Optional: count students grouped by year of birth
    @Query("SELECT YEAR(s.dateNaissance), COUNT(s) FROM Student s GROUP BY YEAR(s.dateNaissance)")
    Collection<Object[]> findNbrStudentByYear();
}
