package org.app.cleanarchitecture.infrastructure.adapter.out.persistence.jpa.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author Alonso
 */
@Entity
@Table(name = "student_course",
    uniqueConstraints = {
        @UniqueConstraint(name = "uk_student_course", columnNames = {"student_id", "course_id"})
    })
@Data
public class StudentCourseJpaEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "student_course_id")
  private Integer studentCourseId;

  @Column(name = "student_id", nullable = false)
  private Integer studentId;

  @Column(name = "course_id", nullable = false)
  private Integer courseId;

  @Column(name = "assigned_at", nullable = false)
  private LocalDateTime assignedAt = LocalDateTime.now();

  @Column(name = "unassigned_at")
  private LocalDateTime unassignedAt;

  @Column(nullable = false)
  private Boolean active = true;

  public StudentCourseJpaEntity() {}
}
