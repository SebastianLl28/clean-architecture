package org.app.cleanarchitecture.domain.repository;

import org.app.cleanarchitecture.domain.model.Student;
import org.app.cleanarchitecture.domain.model.valueobjects.StudentID;

import java.util.List;
import java.util.Optional;

public interface StudentRepository {

  Optional<Student> findById(Integer id);

  Student mustGet(StudentID id);

  Student save(Student student);

  List<Student> findAll();

  List<Student> findAllByCourseId(Integer courseId);

}
