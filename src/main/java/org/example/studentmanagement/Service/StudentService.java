package org.example.studentmanagement.Service;

import org.example.studentmanagement.entities.Student;
import org.example.studentmanagement.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // ✅ Correct method: just calls the repository
    public Collection<Student> findNbrStudentByYear(int year) {
        return studentRepository.findStudentsByYear(year);
    }

    public Student save(Student student) {
        return studentRepository.save(student);
    }

    public boolean delete(int id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public long countStudents() {
        return studentRepository.count();
    }

    public List<Student> findAll() {
        return studentRepository.findAll();
    }
}
