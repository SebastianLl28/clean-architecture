package org.app.cleanarchitecture.infrastructure.adapter.out.persistence.jpa.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Alonso
 */

@Entity
@Table(name = "section", uniqueConstraints = {
    @UniqueConstraint(name = "uk_section_code", columnNames = {"course_id", "code"})
})
@Data
public class SectionJpaEntity {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "section_id")
  private Integer sectionId;

  @Column(name = "course_id", nullable = false, insertable = false, updatable = false)
  private Integer courseId;

  @Column(name = "teacher_id", nullable = false, insertable = false, updatable = false)
  private Integer teacherId;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "course_id", nullable = false,
      foreignKey = @ForeignKey(name = "fk_course"))
  private CourseJpaEntity course;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "teacher_id", nullable = false,
      foreignKey = @ForeignKey(name = "fk_teacher"))
  private TeacherJpaEntity teacher;

  @Column(nullable = false, length = 20)
  private String code;

  @Column(name = "max_capacity", nullable = false)
  private Integer maxCapacity;

  @Column(nullable = false)
  private Boolean active;

  @Column(name = "created_at")
  private LocalDateTime createdAt;

  @Column(name = "updated_at")
  private LocalDateTime updatedAt;

  @OneToMany(mappedBy = "section")
  private List<EnrollmentJpaEntity> enrollments = new ArrayList<>();

  public SectionJpaEntity() {
  }
}

