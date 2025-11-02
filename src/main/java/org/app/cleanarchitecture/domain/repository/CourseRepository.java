package org.app.cleanarchitecture.domain.repository;


import org.app.cleanarchitecture.domain.model.Course;
import org.app.cleanarchitecture.domain.model.valueobjects.CourseCode;
import org.app.cleanarchitecture.domain.model.valueobjects.CourseID;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface CourseRepository {
  Optional<Course> findById(Integer id);
  Course save(Course course);

  boolean existsByCodeAndCareerId(CourseCode code, Integer careerId);

  void mustExist(CourseID id);


  List<Course> findByCareerId(Integer careerId);
  List<Course> findByCareerIdAndActive(Integer careerId, boolean active);
  List<Course> findByCareerIdAndSemesterLevel(Integer careerId, int level);

  List<Course> findAll();

//  List<Course> findByCareerIdWithActiveCourses(Integer careerId);


  List<Course> findByCareerIdWithActiveCourses(Integer careerId);
}
