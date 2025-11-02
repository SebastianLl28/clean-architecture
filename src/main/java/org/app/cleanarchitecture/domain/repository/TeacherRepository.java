package org.app.cleanarchitecture.domain.repository;

import org.app.cleanarchitecture.domain.model.Teacher;
import org.app.cleanarchitecture.domain.model.valueobjects.TeacherID;

import java.util.Optional;

public interface TeacherRepository {

  Optional<Teacher> findById(String id);

  void mustExist(TeacherID id);

}
