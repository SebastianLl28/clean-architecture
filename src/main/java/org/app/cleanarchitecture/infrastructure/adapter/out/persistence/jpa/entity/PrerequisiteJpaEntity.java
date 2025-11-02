package org.app.cleanarchitecture.infrastructure.adapter.out.persistence.jpa.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author Alonso
 */
@Entity
@Table(name = "prerequisite", uniqueConstraints = {
    @UniqueConstraint(name = "uk_prerequisite", columnNames = {"course_id", "required_course_id"})
})
@Data
public class PrerequisiteJpaEntity {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "prerequisite_id")
  private Integer prerequisiteId;

  @Column(name = "course_id", nullable = false, insertable = false, updatable = false)
  private Integer courseId;

  @Column(name = "required_course_id", nullable = false, insertable = false, updatable = false)
  private Integer requiredCourseId;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "course_id", nullable = false,
      foreignKey = @ForeignKey(name = "fk_course"))
  private CourseJpaEntity course;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "required_course_id", nullable = false,
      foreignKey = @ForeignKey(name = "fk_required_course"))
  private CourseJpaEntity requiredCourse;

  @Column(name = "registration_date")
  private LocalDateTime registrationDate;
}
